package com.example.aibusinessassistantforsmallbusinesses.ui.business.invoices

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceStatus
import com.example.aibusinessassistantforsmallbusinesses.util.BusinessProfileManager
import com.example.aibusinessassistantforsmallbusinesses.util.PdfGenerator
import java.util.Locale

@Composable
fun InvoiceListScreen(
    invoiceViewModel: InvoiceViewModel = viewModel(),
    onCreateInvoice: () -> Unit = {}
) {
    val invoices by invoiceViewModel.invoices.collectAsState()
    val selectedStatus by invoiceViewModel.selectedStatusFilter.collectAsState()
    val context = LocalContext.current

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onCreateInvoice,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "New Invoice"
                )
            }
        }
    ) { padding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Invoices & Quotations",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                // Status Filter Chips
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedStatus == null,
                            onClick = { invoiceViewModel.selectedStatusFilter.value = null },
                            label = { Text("All Invoices") }
                        )
                    }
                    items(InvoiceStatus.entries) { status ->
                        FilterChip(
                            selected = selectedStatus == status,
                            onClick = { invoiceViewModel.selectedStatusFilter.value = status },
                            label = { Text(status.name) }
                        )
                    }
                }

                if (invoices.isEmpty()) {
                    Text(
                        text = "No invoices found. Tap + to create an invoice.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(invoices, key = { it.id }) { invoice ->
                            InvoiceCardItem(
                                invoice = invoice,
                                onMarkPaid = { invoiceViewModel.markInvoiceAsPaid(invoice) },
                                onDelete = { invoiceViewModel.deleteInvoice(invoice) },
                                onExportPdf = {
                                    PdfGenerator.generateInvoicePdf(context, invoice, emptyList())
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InvoiceCardItem(
    invoice: InvoiceEntity,
    onMarkPaid: () -> Unit,
    onDelete: () -> Unit,
    onExportPdf: () -> Unit
) {
    val statusColor = when (invoice.status) {
        InvoiceStatus.PAID -> MaterialTheme.colorScheme.primary
        InvoiceStatus.OVERDUE -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.tertiary
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.ReceiptLong,
                    contentDescription = null,
                    tint = statusColor,
                    modifier = Modifier.padding(end = 12.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${invoice.invoiceNumber} • ${invoice.customerName}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Due: ${invoice.dueDate} • Status: ${invoice.status.name}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                val sym = BusinessProfileManager.profile.collectAsState().value.currencySymbol
                Text(
                    text = "$sym${String.format(Locale.US, "%.2f", invoice.totalAmount)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (invoice.status != InvoiceStatus.PAID) {
                    OutlinedButton(
                        onClick = onMarkPaid,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Check, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Mark Paid", style = MaterialTheme.typography.bodySmall)
                    }
                }

                IconButton(onClick = onExportPdf) {
                    Icon(
                        imageVector = Icons.Default.PictureAsPdf,
                        contentDescription = "Export PDF",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete Invoice",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
