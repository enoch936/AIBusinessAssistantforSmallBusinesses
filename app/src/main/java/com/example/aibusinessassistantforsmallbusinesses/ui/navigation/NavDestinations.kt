package com.example.aibusinessassistantforsmallbusinesses.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector? = null) {
    // Primary Destinations
    data object Home : Screen("home", "Home", Icons.Default.Home)
    data object Customers : Screen("customers", "Customers", Icons.Default.People)
    data object Business : Screen("business", "Business", Icons.Default.BusinessCenter)
    data object Assistant : Screen("assistant", "AI", Icons.Default.Psychology)
    data object More : Screen("more", "More", Icons.Default.MoreHoriz)

    // Business Sub-destinations
    data object Invoices : Screen("invoices", "Invoices & Quotes")
    data object Financials : Screen("financials", "Expenses & Income")
    data object Inventory : Screen("inventory", "Products & Stock")
    data object Appointments : Screen("appointments", "Appointments")
    data object Reports : Screen("reports", "Reports & Analytics")

    // More Sub-destinations
    data object Notifications : Screen("notifications", "Notifications")
    data object Tasks : Screen("tasks", "Tasks & Follow-ups")
    data object Team : Screen("team", "Team & Permissions")
    data object ImportExport : Screen("import_export", "Import & Export")
    data object Subscription : Screen("subscription", "Subscription & Usage")
    data object Profile : Screen("profile", "Business Profile")
    data object Help : Screen("help", "Help & Legal")
    data object Settings : Screen("settings", "Advanced Settings")

    companion object {
        val primaryItems = listOf(Home, Customers, Business, Assistant, More)
    }
}
