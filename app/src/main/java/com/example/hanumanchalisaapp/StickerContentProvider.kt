package com.example.hanumanchalisaapp

import android.content.*
import android.content.res.AssetFileDescriptor
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import java.io.IOException

class StickerContentProvider : ContentProvider() {

    override fun onCreate(): Boolean = true

    override fun query(uri: Uri, projection: Array<out String>?, selection: String?, selectionArgs: Array<out String>?, sortOrder: String?): Cursor? {
        val match = MATCHER.match(uri)
        return when (match) {
            METADATA -> getMetadataCursor()
            METADATA_SPECIFIC -> getMetadataCursor()
            STICKERS -> getStickersCursor()
            else -> null
        }
    }

    private fun getMetadataCursor(): Cursor {
        val cursor = MatrixCursor(arrayOf(
            "sticker_pack_identifier",
            "sticker_pack_name",
            "sticker_pack_publisher",
            "sticker_pack_icon",
            "sticker_pack_publisher_email",
            "sticker_pack_publisher_website",
            "sticker_pack_privacy_policy_website",
            "sticker_pack_license_agreement_website",
            "sticker_pack_animated",
            "android_play_store_link",
            "ios_app_store_link",
            "image_data_version",
            "avoid_cache"
        ))
        
        cursor.addRow(arrayOf(
            "hanuman_pack_1", 
            "Hanuman Stickers", 
            "Hanuman App", 
            "tray_icon.webp",
            "", 
            "", 
            "", 
            "", 
            0,
            "", 
            "",
            "1", // Version string
            0    // avoid_cache bool (0 for false)
        ))
        return cursor
    }

    private fun getStickersCursor(): Cursor {
        val cursor = MatrixCursor(arrayOf("sticker_file_name", "sticker_emoji"))
        for (i in 1..9) {
            cursor.addRow(arrayOf("sticker$i.webp", "🙏"))
        }
        return cursor
    }

    override fun openAssetFile(uri: Uri, mode: String): AssetFileDescriptor? {
        val pathSegments = uri.pathSegments
        if (pathSegments.size < 2) return null

        val fileName = pathSegments[pathSegments.size - 1]
        val identifier = pathSegments[pathSegments.size - 2]

        return try {
            context?.assets?.openFd("$identifier/$fileName")
        } catch (e: IOException) {
            null
        }
    }

    override fun getType(uri: Uri): String? {
        val match = MATCHER.match(uri)
        val auth = "com.example.hanumanchalisaapp.sticker_content_provider"
        return when (match) {
            METADATA -> "vnd.android.cursor.dir/vnd.$auth.metadata"
            METADATA_SPECIFIC -> "vnd.android.cursor.item/vnd.$auth.metadata"
            STICKERS -> "vnd.android.cursor.dir/vnd.$auth.stickers"
            STICKERS_ASSET -> "image/webp"
            else -> null
        }
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri? = null
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int = 0
    override fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<out String>?): Int = 0

    companion object {
        private const val METADATA = 1
        private const val METADATA_SPECIFIC = 2
        private const val STICKERS = 3
        private const val STICKERS_ASSET = 4
        private val MATCHER = UriMatcher(UriMatcher.NO_MATCH)

        init {
            val authority = "com.example.hanumanchalisaapp.sticker_content_provider"
            MATCHER.addURI(authority, "metadata", METADATA)
            MATCHER.addURI(authority, "metadata/*", METADATA_SPECIFIC)
            MATCHER.addURI(authority, "stickers/*", STICKERS)
            MATCHER.addURI(authority, "stickers_asset/*/*", STICKERS_ASSET)
        }
    }
}