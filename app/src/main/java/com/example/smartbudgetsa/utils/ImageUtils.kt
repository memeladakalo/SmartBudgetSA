package com.example.smartbudgetsa.utils

import android.content.ContentResolver
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Environment
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

/**
 * ImageUtils - Helper functions for handling images
 * Saves images to app's private storage to avoid permission issues
 */
object ImageUtils {

    /**
     * Save a photo from URI to app's private storage
     * Returns a new URI pointing to the saved file
     */
    fun savePhotoToInternalStorage(context: Context, photoUri: Uri): Uri? {
        return try {
            // Open input stream from original URI
            val inputStream = context.contentResolver.openInputStream(photoUri)

            // Create a unique filename
            val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
            val fileName = "JPEG_${timeStamp}.jpg"

            // Get the app's private directory (no permissions needed)
            val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
            val file = File(storageDir, fileName)

            // Write the image to the file
            FileOutputStream(file).use { outputStream ->
                inputStream?.copyTo(outputStream)
            }

            inputStream?.close()

            // Return the URI of the saved file
            Uri.fromFile(file)

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Get a Bitmap from URI for preview (resized to avoid memory issues)
     */
    fun getResizedBitmap(contentResolver: ContentResolver, uri: Uri, maxSize: Int = 1024): Bitmap? {
        return try {
            val options = BitmapFactory.Options().apply {
                inJustDecodeBounds = true
            }
            contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream, null, options)
            }

            // Calculate sample size
            var sampleSize = 1
            while (options.outWidth / sampleSize > maxSize && options.outHeight / sampleSize > maxSize) {
                sampleSize *= 2
            }

            val decodeOptions = BitmapFactory.Options().apply {
                inSampleSize = sampleSize
            }

            contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream, null, decodeOptions)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Delete a photo file
     */
    fun deletePhoto(photoPath: String?): Boolean {
        if (photoPath.isNullOrEmpty()) return false

        return try {
            val file = File(Uri.parse(photoPath).path ?: return false)
            file.delete()
        } catch (e: Exception) {
            false
        }
    }
}