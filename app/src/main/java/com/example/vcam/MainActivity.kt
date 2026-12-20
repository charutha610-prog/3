package com.example.vcam

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ImageView
import android.widget.VideoView
import android.widget.MediaController
import android.widget.Toast
import android.graphics.Color
import android.net.Uri
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : Activity() {
    private lateinit var previewImage: ImageView
    private lateinit var previewVideo: VideoView
    private lateinit var status: TextView

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) showImage(uri)
    }

    private val pickVideo = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) showVideo(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(Color.rgb(15, 18, 28))
        }

        val title = TextView(this).apply {
            text = "VCam"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        page.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "Virtual media preview"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 4, 0, 18)
        }
        page.addView(subtitle, matchWrap())

        status = TextView(this).apply {
            text = "Select a photo or video to preview"
            textSize = 14f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(8, 10, 8, 10)
        }
        page.addView(status, matchWrap())

        val previewFrame = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.BLACK)
        }
        val frameParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ).apply { setMargins(0, 12, 0, 18) }
        page.addView(previewFrame, frameParams)

        previewImage = ImageView(this).apply {
            visibility = View.GONE
            scaleType = ImageView.ScaleType.FIT_CENTER
            adjustViewBounds = true
        }
        previewFrame.addView(previewImage, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
        ))

        previewVideo = VideoView(this).apply { visibility = View.GONE }
        previewFrame.addView(previewVideo, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
        ))

        val photoButton = makeButton("Choose Photo") { pickImage.launch("image/*") }
        page.addView(photoButton, buttonParams())

        val videoButton = makeButton("Choose Video") { pickVideo.launch("video/*") }
        page.addView(videoButton, buttonParams())

        val clearButton = makeButton("Clear Preview") {
            previewVideo.stopPlayback()
            previewVideo.visibility = View.GONE
            previewImage.setImageDrawable(null)
            previewImage.visibility = View.GONE
            status.text = "Select a photo or video to preview"
        }
        page.addView(clearButton, buttonParams())

        val note = TextView(this).apply {
            text = "Note: VCam previews selected media inside this app. It does not replace the Android system camera in WhatsApp, Chrome, or other apps."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(2, 12, 2, 0)
        }
        page.addView(note, matchWrap())

        setContentView(page)
    }

    private fun showImage(uri: Uri) {
        previewVideo.stopPlayback()
        previewVideo.visibility = View.GONE
        previewImage.setImageURI(uri)
        previewImage.visibility = View.VISIBLE
        status.text = "Photo preview"
    }

    private fun showVideo(uri: Uri) {
        previewImage.setImageDrawable(null)
        previewImage.visibility = View.GONE
        previewVideo.visibility = View.VISIBLE
        previewVideo.setVideoURI(uri)
        previewVideo.setMediaController(MediaController(this))
        previewVideo.setOnPreparedListener { player ->
            player.isLooping = true
            previewVideo.start()
            status.text = "Video preview"
        }
        previewVideo.setOnErrorListener { _, _, _ ->
            Toast.makeText(this, "Unable to play this video", Toast.LENGTH_SHORT).show()
            true
        }
    }

    private fun makeButton(label: String, action: () -> Unit) = Button(this).apply {
        text = label
        isAllCaps = false
        textSize = 16f
        setOnClickListener { action() }
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun buttonParams() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
    ).apply { setMargins(0, 5, 0, 5) }
}
