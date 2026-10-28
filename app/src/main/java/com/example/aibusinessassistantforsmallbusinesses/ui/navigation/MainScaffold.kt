package com.example.aibusinessassistantforsmallbusinesses.ui.navigation

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.aibusinessassistantforsmallbusinesses.ui.assistant.AssistantScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.business.BusinessScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.business.appointments.AppointmentsScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.business.expenses.ExpenseListScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.business.inventory.InventoryListScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.business.invoices.CreateInvoiceScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.business.invoices.InvoiceListScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.business.reports.ReportsScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.customers.CustomersScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.dashboard.HomeScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.MoreScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.help.HelpScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.importexport.ImportExportScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.notifications.NotificationsScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.profile.ProfileScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.subscription.SubscriptionScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.tasks.TasksScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.team.TeamScreen

@Composable
fun MainScaffold(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 3.dp,
                modifier = Modifier.height(64.dp)
            ) {
                Screen.primaryItems.forEach { screen ->
                    val selected = currentRoute == screen.route
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            if (currentRoute != screen.route) {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            screen.icon?.let { icon ->
                                Icon(
                                    imageVector = icon,
                                    contentDescription = screen.title,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        },
                        label = {
                            Text(
                                text = screen.title,
                                fontSize = 11.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToInvoices = { navController.navigate(Screen.Invoices.route) },
                    onNavigateToExpenses = { navController.navigate(Screen.Financials.route) },
                    onNavigateToCustomers = { navController.navigate(Screen.Customers.route) },
                    onNavigateToAssistant = { navController.navigate(Screen.Assistant.route) }
                )
            }
            composable(Screen.Customers.route) {
                CustomersScreen()
            }
            composable(Screen.Business.route) {
                BusinessScreen(
                    onNavigateToInvoices = { navController.navigate(Screen.Invoices.route) },
                    onNavigateToFinancials = { navController.navigate(Screen.Financials.route) },
                    onNavigateToInventory = { navController.navigate(Screen.Inventory.route) },
                    onNavigateToAppointments = { navController.navigate(Screen.Appointments.route) },
                    onNavigateToReports = { navController.navigate(Screen.Reports.route) }
                )
            }
            composable(Screen.Assistant.route) {
                AssistantScreen()
            }
            composable(Screen.More.route) {
                MoreScreen(
                    onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) },
                    onNavigateToTasks = { navController.navigate(Screen.Tasks.route) },
                    onNavigateToTeam = { navController.navigate(Screen.Team.route) },
                    onNavigateToImportExport = { navController.navigate(Screen.ImportExport.route) },
                    onNavigateToSubscription = { navController.navigate(Screen.Subscription.route) },
                    onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                    onNavigateToHelp = { navController.navigate(Screen.Help.route) }
                )
            }
            composable(Screen.Invoices.route) {
                InvoiceListScreen(
                    onCreateInvoice = { navController.navigate("create_invoice") }
                )
            }
            composable("create_invoice") {
                CreateInvoiceScreen(
                    onInvoiceCreated = { navController.popBackStack() },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Financials.route) {
                ExpenseListScreen()
            }
            composable(Screen.Inventory.route) {
                InventoryListScreen()
            }
            composable(Screen.Appointments.route) {
                AppointmentsScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Reports.route) {
                ReportsScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Notifications.route) {
                NotificationsScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Tasks.route) {
                TasksScreen()
            }
            composable(Screen.Team.route) {
                TeamScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.ImportExport.route) {
                ImportExportScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Subscription.route) {
                SubscriptionScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Help.route) {
                HelpScreen(
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
