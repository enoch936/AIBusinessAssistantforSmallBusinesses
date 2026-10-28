package com.example.aibusinessassistantforsmallbusinesses.data.ai

import java.util.UUID

class FirebaseAiServiceImpl : AiService {

    override suspend fun processUserPrompt(
        prompt: String,
        contextData: BusinessContextData
    ): AiResponse {
        val lowerPrompt = prompt.lowercase()

        return when {
            lowerPrompt.contains("overdue") || lowerPrompt.contains("unpaid") || lowerPrompt.contains("reminder") -> {
                val text = if (contextData.overdueInvoicesCount > 0) {
                    "You currently have ${contextData.overdueInvoicesCount} overdue invoices totaling $${contextData.totalOverdueAmount}."
                } else {
                    "Great news! You have no overdue invoices at this time."
                }

                val action = if (contextData.overdueInvoicesCount > 0) {
                    ProposedAction(
                        actionId = UUID.randomUUID().toString(),
                        title = "Draft Payment Reminder",
                        description = "Draft polite SMS & email reminder for overdue client balance ($${contextData.totalOverdueAmount})",
                        actionType = ActionType.CREATE_PAYMENT_REMINDER,
                        targetData = mapOf("amount" to contextData.totalOverdueAmount.toString())
                    )
                } else null

                AiResponse(replyText = text, proposedAction = action)
            }

            lowerPrompt.contains("sales") || lowerPrompt.contains("revenue") || lowerPrompt.contains("summary") || lowerPrompt.contains("profit") -> {
                val netProfit = contextData.monthlyRevenue - contextData.monthlyExpenses
                val text = "Monthly Revenue: $${contextData.monthlyRevenue}\nMonthly Expenses: $${contextData.monthlyExpenses}\nEstimated Net Profit: $$netProfit"
                AiResponse(replyText = text)
            }

            lowerPrompt.contains("stock") || lowerPrompt.contains("inventory") || lowerPrompt.contains("low") -> {
                val text = if (contextData.lowStockCount > 0) {
                    "You have ${contextData.lowStockCount} items running low in stock."
                } else {
                    "All inventory levels are above thresholds."
                }

                val action = if (contextData.lowStockCount > 0) {
                    ProposedAction(
                        actionId = UUID.randomUUID().toString(),
                        title = "Create Stock Reorder Task",
                        description = "Add follow-up task to reorder ${contextData.lowStockCount} low-stock inventory items",
                        actionType = ActionType.ADD_FOLLOW_UP_TASK
                    )
                } else null

                AiResponse(replyText = text, proposedAction = action)
            }

            else -> {
                AiResponse(
                    replyText = "I analyzed your business request: \"$prompt\". Your business currently has ${contextData.overdueInvoicesCount} overdue invoices and $${contextData.monthlyRevenue} monthly revenue."
                )
            }
        }
    }
}
