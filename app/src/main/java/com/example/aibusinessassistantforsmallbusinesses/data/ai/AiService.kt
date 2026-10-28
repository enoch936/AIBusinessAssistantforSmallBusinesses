package com.example.aibusinessassistantforsmallbusinesses.data.ai

data class AiResponse(
    val replyText: String,
    val proposedAction: ProposedAction? = null
)

data class ProposedAction(
    val actionId: String,
    val title: String,
    val description: String,
    val actionType: ActionType,
    val targetData: Map<String, String> = emptyMap()
)

enum class ActionType {
    DRAFT_INVOICE,
    CREATE_PAYMENT_REMINDER,
    ADD_FOLLOW_UP_TASK,
    ADJUST_STOCK
}

interface AiService {
    suspend fun processUserPrompt(
        prompt: String,
        contextData: BusinessContextData
    ): AiResponse
}

data class BusinessContextData(
    val overdueInvoicesCount: Int,
    val totalOverdueAmount: Double,
    val lowStockCount: Int,
    val monthlyRevenue: Double,
    val monthlyExpenses: Double,
    val pendingTasksCount: Int
)
