package com.example.aibusinessassistantforsmallbusinesses.ui.more

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material.icons.filled.Tune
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
fun MoreScreen(
    onNavigateToNotifications: () -> Unit = {},
    onNavigateToTasks: () -> Unit = {},
    onNavigateToTeam: () -> Unit = {},
    onNavigateToImportExport: () -> Unit = {},
    onNavigateToSubscription: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onNavigateToHelp: () -> Unit = {}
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
                text = "More & Settings",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    MoreOptionCard(
                        title = "Notifications & Reminders",
                        subtitle = "Alerts for overdue invoices, appointments, and tasks",
                        icon = Icons.Default.Notifications,
                        onClick = onNavigateToNotifications
                    )
                }
                item {
                    MoreOptionCard(
                        title = "Tasks & Follow-ups",
                        subtitle = "Pending client action items and operational checklists",
                        icon = Icons.Default.TaskAlt,
                        onClick = onNavigateToTasks
                    )
                }
                item {
                    MoreOptionCard(
                        title = "Team & Permissions",
                        subtitle = "Invite staff, set owner/admin/manager role access",
                        icon = Icons.Default.Group,
                        onClick = onNavigateToTeam
                    )
                }

                item {
                    MoreOptionCard(
                        title = "Import & Export Data",
                        subtitle = "Backup database, CSV export for invoices & expenses",
                        icon = Icons.Default.Download,
                        onClick = onNavigateToImportExport
                    )
                }
                item {
                    MoreOptionCard(
                        title = "Subscription & Usage",
                        subtitle = "Free plan status, AI quotas, upgrade options",
                        icon = Icons.Default.Star,
                        onClick = onNavigateToSubscription
                    )
                }
                item {
                    MoreOptionCard(
                        title = "Business Profile",
                        subtitle = "Currency, tax settings, address, branding logo",
                        icon = Icons.Default.Settings,
                        onClick = onNavigateToProfile
                    )
                }
                item {
                    MoreOptionCard(
                        title = "Advanced Settings",
                        subtitle = "AI prompt suggestions, DB backup, view modes",
                        icon = Icons.Default.Tune,
                        onClick = onNavigateToSettings
                    )
                }
                item {
                    MoreOptionCard(
                        title = "Help, Feedback & Legal",
                        subtitle = "Documentation, privacy policy, terms, support contact",
                        icon = Icons.Default.HelpOutline,
                        onClick = onNavigateToHelp
                    )
                }
            }
        }
    }
}

@Composable
fun MoreOptionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(end = 14.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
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
