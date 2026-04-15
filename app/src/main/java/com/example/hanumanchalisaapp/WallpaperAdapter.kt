package com.example.hanumanchalisaapp

import android.app.AlertDialog
import android.app.WallpaperManager
import android.content.Context
import android.graphics.BitmapFactory
import android.os.Build
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WallpaperAdapter(private val images: List<Int>) :
    RecyclerView.Adapter<WallpaperAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.ivWallpaper)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_wallpaper, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val imageResId = images[position]

        Glide.with(holder.itemView.context)
            .load(imageResId)
            .skipMemoryCache(true)
            .diskCacheStrategy(DiskCacheStrategy.NONE)
            .into(holder.imageView)

        holder.itemView.setOnClickListener {
            showOptions(holder.itemView.context, imageResId)
        }
    }

    override fun getItemCount(): Int = images.size // Yeh repeat hone se rokega

    private fun showOptions(context: Context, resId: Int) {
        val options = arrayOf("Home Screen", "Lock Screen", "Both")
        AlertDialog.Builder(context)
            .setTitle("Set Wallpaper")
            .setItems(options) { _, which ->
                setWallpaperLogic(context, resId, which + 1)
            }.show()
    }

    private fun setWallpaperLogic(context: Context, resId: Int, type: Int) {
        val progressDialog = AlertDialog.Builder(context).setMessage("Setting...").setCancelable(false).show()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val wm = WallpaperManager.getInstance(context)
                val bitmap = BitmapFactory.decodeResource(context.resources, resId)

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    when (type) {
                        1 -> wm.setBitmap(bitmap, null, true, WallpaperManager.FLAG_SYSTEM)
                        2 -> wm.setBitmap(bitmap, null, true, WallpaperManager.FLAG_LOCK)
                        3 -> {
                            wm.setBitmap(bitmap, null, true, WallpaperManager.FLAG_SYSTEM)
                            wm.setBitmap(bitmap, null, true, WallpaperManager.FLAG_LOCK)
                        }
                    }
                } else {
                    wm.setBitmap(bitmap)
                }
                withContext(Dispatchers.Main) {
                    progressDialog.dismiss()
                    Toast.makeText(context, "Done!", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    progressDialog.dismiss()
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}