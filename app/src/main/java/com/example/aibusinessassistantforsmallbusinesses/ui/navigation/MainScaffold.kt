package com.example.aibusinessassistantforsmallbusinesses.ui.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.example.aibusinessassistantforsmallbusinesses.ui.more.settings.SettingsScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.subscription.SubscriptionScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.tasks.TasksScreen
import com.example.aibusinessassistantforsmallbusinesses.ui.more.team.TeamScreen
import com.example.aibusinessassistantforsmallbusinesses.util.BusinessProfileManager
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScaffold(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val isPrimaryRoute = Screen.primaryItems.any { it.route == currentRoute }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val profile by BusinessProfileManager.profile.collectAsState()

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = isPrimaryRoute,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(300.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Drawer Header
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Business,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(28.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = profile.businessName,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Text(
                                        text = profile.ownerName,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Quick Workspace Links",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 8.dp)
                    )

                    NavigationDrawerItem(
                        label = { Text("Reports & Analytics") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(Screen.Reports.route)
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Invoices & Quotations") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(Screen.Invoices.route)
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Expenses & Spending") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(Screen.Financials.route)
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Products & Inventory") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(Screen.Inventory.route)
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Appointments & Bookings") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(Screen.Appointments.route)
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Advanced Settings") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(Screen.Settings.route)
                        }
                    )
                }
            }
        }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Scaffold(
                topBar = {
                    if (isPrimaryRoute) {
                        TopAppBar(
                            title = { Text("PARCHXA Business", fontSize = 16.sp, fontWeight = FontWeight.Bold) },
                            navigationIcon = {
                                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                    Icon(imageVector = Icons.Default.Menu, contentDescription = "Open Sidebar Drawer")
                                }
                            }
                        )
                    }
                },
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
                            onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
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
                    composable(Screen.Settings.route) {
                        SettingsScreen(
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
