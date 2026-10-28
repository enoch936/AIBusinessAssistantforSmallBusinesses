package com.example.aibusinessassistantforsmallbusinesses.ui.assistant

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibusinessassistantforsmallbusinesses.data.ai.AiResponse
import com.example.aibusinessassistantforsmallbusinesses.data.ai.BusinessContextData
import com.example.aibusinessassistantforsmallbusinesses.data.ai.FirebaseAiServiceImpl
import com.example.aibusinessassistantforsmallbusinesses.data.local.ParchxaDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

data class UiChatMessage(
    val id: String,
    val sender: ChatSender,
    val text: String,
    val aiResponse: AiResponse? = null,
    var isActionConfirmed: Boolean = false
)

enum class ChatSender { USER, ASSISTANT }

class AiAssistantViewModel(application: Application) : AndroidViewModel(application) {

    private val db = ParchxaDatabase.getDatabase(application)
    private val aiService = FirebaseAiServiceImpl()

    private val _messages = MutableStateFlow<List<UiChatMessage>>(
        listOf(
            UiChatMessage(
                id = "1",
                sender = ChatSender.ASSISTANT,
                text = "Hello! I am your PARCHXA AI Business Assistant. Ask me to summarize sales, identify overdue invoices, check low stock, or prepare follow-ups."
            )
        )
    )
    val messages: StateFlow<List<UiChatMessage>> = _messages.asStateFlow()

    fun sendMessage(userPrompt: String) {
        if (userPrompt.isBlank()) return

        val userMsg = UiChatMessage(
            id = System.currentTimeMillis().toString(),
            sender = ChatSender.USER,
            text = userPrompt
        )
        _messages.value = _messages.value + userMsg

        viewModelScope.launch {
            // Gather ground-truth context data from Room DB
            val invoices = db.invoiceDao().getAllInvoices().first()
            val overdueInvoices = invoices.filter { it.status == InvoiceStatus.OVERDUE }
            val overdueTotal = overdueInvoices.sumOf { it.totalAmount }

            val products = db.productDao().getAllProducts().first()
            val lowStockCount = products.count { it.stockQuantity <= it.lowStockThreshold }

            val totalExpenses = db.expenseDao().getTotalExpenses().first() ?: 0.0

            val contextData = BusinessContextData(
                overdueInvoicesCount = overdueInvoices.size,
                totalOverdueAmount = overdueTotal,
                lowStockCount = lowStockCount,
                monthlyRevenue = invoices.sumOf { it.totalAmount },
                monthlyExpenses = totalExpenses,
                pendingTasksCount = 1
            )

            val aiResponse = aiService.processUserPrompt(userPrompt, contextData)

            val assistantMsg = UiChatMessage(
                id = (System.currentTimeMillis() + 1).toString(),
                sender = ChatSender.ASSISTANT,
                text = aiResponse.replyText,
                aiResponse = aiResponse
            )
            _messages.value = _messages.value + assistantMsg
        }
    }

    fun confirmActionProposal(messageId: String) {
        _messages.value = _messages.value.map { msg ->
            if (msg.id == messageId) {
                msg.copy(isActionConfirmed = true)
            } else msg
        }
    }
}
