package com.example.smartbudgetsa.utils;

/**
 * ImageUtils - Helper functions for handling images
 * Saves images to app's private storage to avoid permission issues
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\"\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a8\u0006\u0014"}, d2 = {"Lcom/example/smartbudgetsa/utils/ImageUtils;", "", "<init>", "()V", "savePhotoToInternalStorage", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "photoUri", "getResizedBitmap", "Landroid/graphics/Bitmap;", "contentResolver", "Landroid/content/ContentResolver;", "uri", "maxSize", "", "deletePhoto", "", "photoPath", "", "app_debug"})
public final class ImageUtils {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.smartbudgetsa.utils.ImageUtils INSTANCE = null;
    
    private ImageUtils() {
        super();
    }
    
    /**
     * Save a photo from URI to app's private storage
     * Returns a new URI pointing to the saved file
     */
    @org.jetbrains.annotations.Nullable()
    public final android.net.Uri savePhotoToInternalStorage(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.net.Uri photoUri) {
        return null;
    }
    
    /**
     * Get a Bitmap from URI for preview (resized to avoid memory issues)
     */
    @org.jetbrains.annotations.Nullable()
    public final android.graphics.Bitmap getResizedBitmap(@org.jetbrains.annotations.NotNull()
    android.content.ContentResolver contentResolver, @org.jetbrains.annotations.NotNull()
    android.net.Uri uri, int maxSize) {
        return null;
    }
    
    /**
     * Delete a photo file
     */
    public final boolean deletePhoto(@org.jetbrains.annotations.Nullable()
    java.lang.String photoPath) {
        return false;
    }
}