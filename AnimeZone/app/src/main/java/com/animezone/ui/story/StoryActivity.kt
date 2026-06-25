package com.animezone.ui.story

import android.os.Bundle
import android.os.CountDownTimer
import android.view.GestureDetector
import android.view.MotionEvent
import androidx.appcompat.app.AppCompatActivity
import com.animezone.databinding.ActivityStoryBinding
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

class StoryActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_IMAGE_URL = "extra_image_url"
        const val STORY_DURATION_MS = 6000L
    }

    private lateinit var binding: ActivityStoryBinding
    private var countDownTimer: CountDownTimer? = null
    private var isPaused = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra(EXTRA_TITLE) ?: "Anime Story"
        val imageUrl = intent.getStringExtra(EXTRA_IMAGE_URL) ?: ""

        setupUI(title, imageUrl)
        setupGestures()
        startTimer()
    }

    private fun setupUI(title: String, imageUrl: String) {
        binding.tvStoryTitle.text = title
        binding.btnClose.setOnClickListener { finish() }

        Glide.with(this)
            .load(imageUrl)
            .transition(DrawableTransitionOptions.withCrossFade())
            .into(binding.ivStoryImage)
    }

    private fun startTimer() {
        binding.progressStory.max = 100
        binding.progressStory.progress = 0

        countDownTimer = object : CountDownTimer(STORY_DURATION_MS, 60) {
            override fun onTick(millisUntilFinished: Long) {
                if (!isPaused) {
                    val progress = ((STORY_DURATION_MS - millisUntilFinished) * 100 / STORY_DURATION_MS).toInt()
                    binding.progressStory.progress = progress
                }
            }
            override fun onFinish() {
                binding.progressStory.progress = 100
                finish()
            }
        }.start()
    }

    private fun setupGestures() {
        val gestureDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onLongPress(e: MotionEvent) {
                // Hold to pause
                isPaused = true
                binding.ivPauseIcon.animate().alpha(1f).setDuration(200).start()
            }
        })

        binding.root.setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            if (event.action == MotionEvent.ACTION_UP && isPaused) {
                isPaused = false
                binding.ivPauseIcon.animate().alpha(0f).setDuration(200).start()
            }
            true
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}
