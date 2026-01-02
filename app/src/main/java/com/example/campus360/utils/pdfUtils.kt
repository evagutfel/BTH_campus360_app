package com.example.campus360.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import java.io.File
import java.io.FileOutputStream

fun loadPdfAsBitmap(context: Context, assetName: String): Bitmap? {
    var fileDescriptor: ParcelFileDescriptor? = null
    var pdfRenderer: PdfRenderer? = null
    var currentPage: PdfRenderer.Page? = null

    return try {
        // 1. Copy the asset to a temp file in the cache directory
        // This bypasses compression issues with direct asset access
        val tempFile = File(context.cacheDir, "temp_render.pdf")

        context.assets.open(assetName).use { inputStream ->
            FileOutputStream(tempFile).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }

        // 2. Open the temp file
        fileDescriptor = ParcelFileDescriptor.open(tempFile, ParcelFileDescriptor.MODE_READ_ONLY)

        // 3. Render the PDF
        pdfRenderer = PdfRenderer(fileDescriptor)
        currentPage = pdfRenderer.openPage(0)

        val bitmap = Bitmap.createBitmap(
            currentPage.width,
            currentPage.height,
            Bitmap.Config.ARGB_8888
        )

        currentPage.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)

        bitmap
    } catch (e: Exception) {
        e.printStackTrace() // Check Logcat for specific errors
        null
    } finally {
        // 4. Cleanup
        try {
            currentPage?.close()
            pdfRenderer?.close()
            fileDescriptor?.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
