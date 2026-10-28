package com.example.aibusinessassistantforsmallbusinesses.ui.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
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
    val isPrimaryRoute = Screen.primaryItems.any { it.route == currentRoute }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            bottomBar = {
                AnimatedVisibility(
                    visible = isPrimaryRoute,
                    enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                    exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
                ) {
                    FloatingCurvedBottomBar(
                        currentRoute = currentRoute,
                        onNavigate = { screen ->
                            if (currentRoute != screen.route) {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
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
}

@Composable
fun FloatingCurvedBottomBar(
    currentRoute: String?,
    onNavigate: (Screen) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .height(62.dp),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
        tonalElevation = 8.dp,
        shadowElevation = 12.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            tonalElevation = 0.dp,
            modifier = Modifier.fillMaxSize()
        ) {
            Screen.primaryItems.forEach { screen ->
                val selected = currentRoute == screen.route
                val iconScale by animateFloatAsState(
                    targetValue = if (selected) 1.15f else 1.0f,
                    label = "iconScale"
                )

                NavigationBarItem(
                    selected = selected,
                    onClick = { onNavigate(screen) },
                    icon = {
                        screen.icon?.let { icon ->
                            Icon(
                                imageVector = icon,
                                contentDescription = screen.title,
                                modifier = Modifier
                                    .size(20.dp)
                                    .graphicsLayer {
                                        scaleX = iconScale
                                        scaleY = iconScale
                                    }
                            )
                        }
                    },
                    label = {
                        Text(
                            text = screen.title,
                            fontSize = 10.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                )
            }
        }
    }
}
