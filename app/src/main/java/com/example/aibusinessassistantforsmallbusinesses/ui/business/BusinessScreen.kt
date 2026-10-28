package com.example.aibusinessassistantforsmallbusinesses.ui.business

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun BusinessScreen(
    onNavigateToInvoices: () -> Unit = {},
    onNavigateToFinancials: () -> Unit = {},
    onNavigateToInventory: () -> Unit = {},
    onNavigateToAppointments: () -> Unit = {},
    onNavigateToReports: () -> Unit = {}
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Business Management",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    BusinessModuleCard(
                        title = "Invoices & Quotations",
                        description = "Create, edit, send, and track status of invoices and quotes",
                        icon = Icons.Default.ReceiptLong,
                        onClick = onNavigateToInvoices
                    )
                }
                item {
                    BusinessModuleCard(
                        title = "Expenses & Income",
                        description = "Log transactions, categorize spending, and review income",
                        icon = Icons.Default.Savings,
                        onClick = onNavigateToFinancials
                    )
                }
                item {
                    BusinessModuleCard(
                        title = "Products & Inventory",
                        description = "Manage stock on hand, SKUs, low-stock alerts, and cost prices",
                        icon = Icons.Default.Inventory2,
                        onClick = onNavigateToInventory
                    )
                }
                item {
                    BusinessModuleCard(
                        title = "Appointments & Services",
                        description = "Schedule client bookings, set service rates, and manage availability",
                        icon = Icons.Default.CalendarMonth,
                        onClick = onNavigateToAppointments
                    )
                }
                item {
                    BusinessModuleCard(
                        title = "Reports & Analytics",
                        description = "Financial summaries, cash flow forecasts, and profit calculations",
                        icon = Icons.Default.BarChart,
                        onClick = onNavigateToReports
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessModuleCard(
    title: String,
    description: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(end = 16.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
