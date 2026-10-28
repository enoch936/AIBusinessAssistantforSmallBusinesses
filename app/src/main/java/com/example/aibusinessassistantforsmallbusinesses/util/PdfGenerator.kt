package com.example.aibusinessassistantforsmallbusinesses.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceItemEntity
import java.io.File
import java.io.FileOutputStream

object PdfGenerator {

    fun generateInvoicePdf(
        context: Context,
        invoice: InvoiceEntity,
        items: List<InvoiceItemEntity>
    ): File? {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // Standard A4 size in points
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas

        val paint = Paint()
        val titlePaint = Paint()

        // Header Title
        titlePaint.color = Color.parseColor("#1E3A8A") // Parchxa Primary Blue
        titlePaint.textSize = 24f
        titlePaint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        canvas.drawText("PARCHXA BUSINESS", 40f, 60f, titlePaint)

        // Document Type
        paint.color = Color.DKGRAY
        paint.textSize = 16f
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        canvas.drawText("INVOICE #${invoice.invoiceNumber}", 40f, 90f, paint)

        // Metadata
        paint.textSize = 12f
        paint.typeface = Typeface.DEFAULT
        canvas.drawText("Date: ${invoice.issueDate}", 40f, 120f, paint)
        canvas.drawText("Due Date: ${invoice.dueDate}", 40f, 138f, paint)
        canvas.drawText("Status: ${invoice.status.name}", 40f, 156f, paint)

        // Customer Info
        canvas.drawText("Billed To: ${invoice.customerName}", 320f, 120f, paint)

        // Divider Line
        paint.color = Color.LTGRAY
        canvas.drawLine(40f, 180f, 555f, 180f, paint)

        // Table Header
        paint.color = Color.BLACK
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        canvas.drawText("Item / Description", 40f, 210f, paint)
        canvas.drawText("Qty", 320f, 210f, paint)
        canvas.drawText("Price", 400f, 210f, paint)
        canvas.drawText("Total", 480f, 210f, paint)

        canvas.drawLine(40f, 220f, 555f, 220f, paint)

        // Table Rows
        paint.typeface = Typeface.DEFAULT
        var currentY = 240f
        items.forEach { item ->
            canvas.drawText(item.description, 40f, currentY, paint)
            canvas.drawText(item.quantity.toString(), 320f, currentY, paint)
            canvas.drawText("$${item.unitPrice}", 400f, currentY, paint)
            canvas.drawText("$${item.total}", 480f, currentY, paint)
            currentY += 24f
        }

        // Divider Line
        canvas.drawLine(40f, currentY, 555f, currentY, paint)
        currentY += 30f

        // Financial Totals
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        canvas.drawText("Subtotal:", 350f, currentY, paint)
        canvas.drawText("$${invoice.subtotal}", 480f, currentY, paint)

        currentY += 20f
        canvas.drawText("Tax:", 350f, currentY, paint)
        canvas.drawText("$${invoice.taxAmount}", 480f, currentY, paint)

        currentY += 20f
        canvas.drawText("Total Amount:", 350f, currentY, paint)
        titlePaint.textSize = 14f
        canvas.drawText("$${invoice.totalAmount}", 480f, currentY, titlePaint)

        pdfDocument.finishPage(page)

        // Save PDF to cache directory
        val file = File(context.cacheDir, "Invoice_${invoice.invoiceNumber}.pdf")
        return try {
            val outputStream = FileOutputStream(file)
            pdfDocument.writeTo(outputStream)
            outputStream.close()
            pdfDocument.close()
            file
        } catch (e: Exception) {
            e.printStackTrace()
            pdfDocument.close()
            null
        }
    }
}
