package com.example.hanumanchalisaapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hanumanchalisaapp.databinding.ActivityPaathDetailBinding
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.widget.PopupMenu
import android.widget.SeekBar
import android.widget.Toast

class PaathDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaathDetailBinding
    private var mediaPlayer: MediaPlayer? = null
    private val handler = Handler(Looper.getMainLooper())
    private var isPlaying = false
    private var isBhajan = false // Naya flag

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityPaathDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.appBar) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

        val itemId = intent.getIntExtra("ITEM_ID", 1)
        var isHindi = intent.getBooleanExtra("IS_HINDI", false)
        isBhajan = intent.getBooleanExtra("IS_BHAJAN", false) // Flag receive ho raha hai

        // Initial setup
        updateContent(itemId, isHindi)

        binding.tvLanguage.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menu.add("English")
            popup.menu.add("Hindi")
            popup.setOnMenuItemClickListener { menuItem ->
                isHindi = menuItem.title == "Hindi"
                updateContent(itemId, isHindi)
                true
            }
            popup.show()
        }

        setupClickListeners()
        
        if (isBhajan) {
            binding.musicPlayerCard.visibility = android.view.View.GONE
        } else {
            fetchAudioFromApi(itemId)
        }
    }

    private fun updateContent(id: Int, hindi: Boolean) {
        if (isBhajan) {
            binding.tvDetailTitle.text = BhajanData.getBhajanName(id, hindi)
            binding.tvPaathContent.text = BhajanData.getBhajanContent(id, hindi)
        } else {
            binding.tvDetailTitle.text = PaathData.getPaathName(id, hindi)
            binding.tvPaathContent.text = PaathData.getPaathContent(id, hindi)
        }
        binding.tvLanguage.text = if (hindi) "Hi▼" else "En▼"
    }

    private fun setupClickListeners() {
        binding.ivLogo.setOnClickListener { /* Static Logo */ }

        binding.btnPlayPause.setOnClickListener {
            if (isPlaying) pauseMusic() else playMusic()
        }

        binding.btnRewind.setOnClickListener {
            mediaPlayer?.let {
                val currentPos = it.currentPosition
                it.seekTo(currentPos - 10000)
            }
        }

        binding.btnForward.setOnClickListener {
            mediaPlayer?.let {
                val currentPos = it.currentPosition
                it.seekTo(currentPos + 10000)
            }
        }

        binding.seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) mediaPlayer?.seekTo(progress)
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun fetchAudioFromApi(id: Int) {
        // Bhajan ho ya Paath, 'id' unique hoga
        val sampleUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
        setupMediaPlayer(sampleUrl)
    }

    private fun setupMediaPlayer(url: String) {
        try {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer().apply {
                setDataSource(url)
                prepareAsync()
                setOnPreparedListener {
                    binding.seekBar.max = duration
                    binding.btnPlayPause.isEnabled = true
                }
                setOnCompletionListener {
                    this@PaathDetailActivity.isPlaying = false
                    binding.btnPlayPause.setImageResource(R.drawable.play)
                    binding.seekBar.progress = 0
                }
                setOnErrorListener { _, _, _ -> 
                    true 
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun playMusic() {
        mediaPlayer?.start()
        isPlaying = true
        binding.btnPlayPause.setImageResource(android.R.drawable.ic_media_pause)
        updateSeekBar()
    }

    private fun pauseMusic() {
        mediaPlayer?.pause()
        isPlaying = false
        binding.btnPlayPause.setImageResource(R.drawable.play)
    }

    private fun updateSeekBar() {
        mediaPlayer?.let {
            binding.seekBar.progress = it.currentPosition
            if (isPlaying) {
                handler.postDelayed({ updateSeekBar() }, 1000)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
        handler.removeCallbacksAndMessages(null)
    }
}
