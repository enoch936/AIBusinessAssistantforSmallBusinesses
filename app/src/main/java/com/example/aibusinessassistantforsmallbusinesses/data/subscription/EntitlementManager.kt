package com.example.aibusinessassistantforsmallbusinesses.data.subscription

enum class PlanTier {
    FREE,
    PRO,
    BUSINESS
}

data class PlanEntitlements(
    val maxAiQueriesPerDay: Int,
    val canExportPdf: Boolean,
    val canManageTeam: Boolean,
    val maxWorkspaces: Int
)

object EntitlementManager {

    fun getEntitlements(tier: PlanTier): PlanEntitlements {
        return when (tier) {
            PlanTier.FREE -> PlanEntitlements(
                maxAiQueriesPerDay = 10,
                canExportPdf = true,
                canManageTeam = false,
                maxWorkspaces = 1
            )
            PlanTier.PRO -> PlanEntitlements(
                maxAiQueriesPerDay = 100,
                canExportPdf = true,
                canManageTeam = false,
                maxWorkspaces = 1
            )
            PlanTier.BUSINESS -> PlanEntitlements(
                maxAiQueriesPerDay = 1000,
                canExportPdf = true,
                canManageTeam = true,
                maxWorkspaces = 5
            )
        }
    }

    fun isQuotaExceeded(currentUsage: Int, tier: PlanTier): Boolean {
        val limit = getEntitlements(tier).maxAiQueriesPerDay
        return currentUsage >= limit
    }
}
