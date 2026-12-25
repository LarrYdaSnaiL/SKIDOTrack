package com.skidotrack.skidotrack.activities

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.SurfaceTexture
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.Surface
import android.view.TextureView
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.appupdate.AppUpdateOptions
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.ui.AppNavigator
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import java.util.Locale

class SplashActivity : AppCompatActivity(), TextureView.SurfaceTextureListener {

    private lateinit var appUpdateManager: AppUpdateManager
    private lateinit var textureView: TextureView

    private var mediaPlayer: MediaPlayer? = null
    private var videoSurface: Surface? = null
    private var playbackStarted = false
    private var videoRevealed = false
    private var proceeding = false
    private var navigated = false
    private var sessionCheckJob: Deferred<Intent>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        Locale.setDefault(Locale.US)

        sessionCheckJob = lifecycleScope.async { resolveDestinationIntent() }

        val rootContainer = findViewById<View>(R.id.main)
        textureView = findViewById(R.id.splashTexture)
        textureView.surfaceTextureListener = this

        rootContainer.setOnClickListener {
            releasePlayer()
            proceedAfterSplash()
        }
    }

    override fun onSurfaceTextureAvailable(surfaceTexture: SurfaceTexture, width: Int, height: Int) {
        startSplashVideo(surfaceTexture)
    }

    override fun onSurfaceTextureSizeChanged(surface: SurfaceTexture, width: Int, height: Int) = Unit

    override fun onSurfaceTextureDestroyed(surface: SurfaceTexture): Boolean {
        releasePlayer()
        return true
    }

    override fun onSurfaceTextureUpdated(surface: SurfaceTexture) {
        if (playbackStarted && !videoRevealed) {
            revealVideo()
        }
    }

    private fun startSplashVideo(surfaceTexture: SurfaceTexture) {
        releasePlayer()
        playbackStarted = false
        videoRevealed = false

        val surface = Surface(surfaceTexture)
        videoSurface = surface

        val player = MediaPlayer()
        mediaPlayer = player

        try {
            // Direct MediaPlayer never calls AudioManager.requestAudioFocus,
            // so background music/podcasts keep playing uninterrupted.
            player.setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MOVIE)
                    .build()
            )

            val audioManager = getSystemService(Context.AUDIO_SERVICE) as? AudioManager
            if (audioManager?.isMusicActive == true) {
                player.setVolume(0f, 0f)
            }

            resources.openRawResourceFd(R.raw.splash).use { afd ->
                player.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
            }

            player.setSurface(surface)
            player.isLooping = false

            player.setOnInfoListener { _, what, _ ->
                if (what == MediaPlayer.MEDIA_INFO_VIDEO_RENDERING_START) {
                    revealVideo()
                    true
                } else {
                    false
                }
            }

            player.setOnPreparedListener { mp ->
                if (isFinishing || isDestroyed || proceeding) return@setOnPreparedListener
                playbackStarted = true
                mp.start()
            }

            player.setOnCompletionListener {
                proceedAfterSplash()
            }

            player.setOnErrorListener { _, _, _ ->
                releasePlayer()
                proceedAfterSplash()
                true
            }

            player.prepareAsync()
        } catch (e: Exception) {
            Log.e("SplashActivity", "Failed to prepare splash video", e)
            releasePlayer()
            proceedAfterSplash()
        }
    }

    private fun revealVideo() {
        if (videoRevealed) return
        videoRevealed = true
        textureView.alpha = 1f
    }

    private fun releasePlayer() {
        playbackStarted = false
        mediaPlayer?.let { mp ->
            runCatching {
                if (mp.isPlaying) mp.stop()
            }
            runCatching { mp.release() }
        }
        mediaPlayer = null
        videoSurface?.let { runCatching { it.release() } }
        videoSurface = null
    }

    override fun onPause() {
        super.onPause()
        runCatching {
            mediaPlayer?.takeIf { it.isPlaying }?.pause()
        }
    }

    override fun onResume() {
        super.onResume()
        if (!proceeding && playbackStarted) {
            runCatching {
                mediaPlayer?.takeIf { !it.isPlaying }?.start()
            }
        }
    }

    override fun onDestroy() {
        releasePlayer()
        super.onDestroy()
    }

    private fun proceedAfterSplash() {
        if (proceeding || navigated) return
        proceeding = true
        checkForAppUpdates()
    }

    @Suppress("DEPRECATION")
    private fun finishNavigation() {
        if (navigated) return
        navigated = true
        lifecycleScope.launch {
            val nextIntent = sessionCheckJob?.await() ?: resolveDestinationIntent()
            startActivity(nextIntent)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                overrideActivityTransition(
                    OVERRIDE_TRANSITION_OPEN,
                    android.R.anim.fade_in,
                    android.R.anim.fade_out
                )
            } else {
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            }
            finish()
        }
    }

    private suspend fun resolveDestinationIntent(): Intent {
        val session = SessionManager(this)
        if (!session.isLoggedIn()) {
            return Intent(this, MainActivity::class.java)
        }

        return try {
            val api = ApiClient.getService(this)
            val user = api.getMe().user
            session.updateUser(user)
            AppNavigator.resolveAuthenticatedIntent(this, api, session, user)
        } catch (e: Exception) {
            Log.e("SplashActivity", "Failed to verify session", e)
            if (ApiClient.isUnauthorized(e)) {
                session.clear()
            } else {
                Toast.makeText(
                    this,
                    ApiClient.extractErrorMessage(e, "Gagal memverifikasi sesi"),
                    Toast.LENGTH_SHORT
                ).show()
            }
            Intent(this, MainActivity::class.java)
        }
    }

    private fun checkForAppUpdates() {
        appUpdateManager = AppUpdateManagerFactory.create(applicationContext)
        appUpdateManager.appUpdateInfo.addOnSuccessListener { info ->
            if (info.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE &&
                info.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)
            ) {
                appUpdateManager.startUpdateFlowForResult(
                    info,
                    activityResultLauncher,
                    AppUpdateOptions.newBuilder(AppUpdateType.IMMEDIATE).build()
                )
            } else {
                finishNavigation()
            }
        }.addOnFailureListener { exception ->
            Log.e("SplashActivity", "Failed to check for updates: ${exception.message}")
            finishNavigation()
        }
    }

    private val activityResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { result ->
            when (result.resultCode) {
                Activity.RESULT_OK -> finishNavigation()
                else -> Toast.makeText(this, "Update Aplikasi Terlebih Dahulu!", Toast.LENGTH_LONG).show()
            }
        }
}
