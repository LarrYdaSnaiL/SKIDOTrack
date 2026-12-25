package com.skidotrack.skidotrack.ui

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.annotation.ColorRes
import androidx.annotation.StyleRes
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.skidotrack.skidotrack.R

enum class AppThemeMode {
    NEUTRAL,
    BOY,
    GIRL,
}

data class ThemePalette(
    val mode: AppThemeMode,
    @param:StyleRes @get:StyleRes val styleRes: Int,
    @param:ColorRes @get:ColorRes val background: Int,
    @param:ColorRes @get:ColorRes val softSurface: Int,
    @param:ColorRes @get:ColorRes val border: Int,
    @param:ColorRes @get:ColorRes val accent: Int,
    @param:ColorRes @get:ColorRes val primary: Int,
    @param:ColorRes @get:ColorRes val dark: Int,
    @param:ColorRes @get:ColorRes val darkHint: Int,
    @param:ColorRes @get:ColorRes val onPrimary: Int,
    @param:ColorRes @get:ColorRes val headerText: Int,
) {
    fun bgColor(context: Context): Int = ContextCompat.getColor(context, background)
    fun softSurfaceColor(context: Context): Int = ContextCompat.getColor(context, softSurface)
    fun borderColor(context: Context): Int = ContextCompat.getColor(context, border)
    fun accentColor(context: Context): Int = ContextCompat.getColor(context, accent)
    fun primaryColor(context: Context): Int = ContextCompat.getColor(context, primary)
    fun darkColor(context: Context): Int = ContextCompat.getColor(context, dark)
    fun darkHintColor(context: Context): Int = ContextCompat.getColor(context, darkHint)
    fun onPrimaryColor(context: Context): Int = ContextCompat.getColor(context, onPrimary)
    fun headerTextColor(context: Context): Int = ContextCompat.getColor(context, headerText)

    fun colorStateList(context: Context, @ColorRes res: Int): ColorStateList =
        ColorStateList.valueOf(ContextCompat.getColor(context, res))
}

object AppTheme {
    const val EXTRA_THEME_MODE = "themeMode"

    val NEUTRAL_PALETTE = ThemePalette(
        mode = AppThemeMode.NEUTRAL,
        styleRes = R.style.Theme_SKIDOTrack,
        background = R.color.bgDefault,
        softSurface = R.color.lightBrown,
        border = R.color.borderNeutral,
        accent = R.color.brown,
        primary = R.color.brown,
        dark = R.color.darkBrown,
        darkHint = R.color.darkBrown70,
        onPrimary = R.color.white,
        headerText = R.color.darkBrown,
    )

    val BOY_PALETTE = ThemePalette(
        mode = AppThemeMode.BOY,
        styleRes = R.style.Boy,
        background = R.color.bgCowo,
        softSurface = R.color.lightBlue,
        border = R.color.borderBoy,
        accent = R.color.blue,
        primary = R.color.blue,
        dark = R.color.darkBlue,
        darkHint = R.color.darkBlue70,
        onPrimary = R.color.white,
        headerText = R.color.darkBlue,
    )

    val GIRL_PALETTE = ThemePalette(
        mode = AppThemeMode.GIRL,
        styleRes = R.style.Girl,
        background = R.color.bgCewe,
        softSurface = R.color.lightPink,
        border = R.color.borderGirl,
        accent = R.color.pink,
        primary = R.color.pink,
        dark = R.color.darkPink,
        darkHint = R.color.darkPink70,
        onPrimary = R.color.white,
        headerText = R.color.darkPink,
    )

    fun palette(mode: AppThemeMode): ThemePalette = when (mode) {
        AppThemeMode.NEUTRAL -> NEUTRAL_PALETTE
        AppThemeMode.BOY -> BOY_PALETTE
        AppThemeMode.GIRL -> GIRL_PALETTE
    }

    fun fromChildGender(jkAnak: String?): AppThemeMode = when {
        jkAnak.equals("Laki-Laki", ignoreCase = true) -> AppThemeMode.BOY
        jkAnak.equals("Perempuan", ignoreCase = true) -> AppThemeMode.GIRL
        else -> AppThemeMode.NEUTRAL
    }

    fun resolve(intent: Intent?): ThemePalette {
        val explicit = intent?.getStringExtra(EXTRA_THEME_MODE)
        if (!explicit.isNullOrBlank()) {
            val mode = runCatching { AppThemeMode.valueOf(explicit) }.getOrNull()
            if (mode != null) return palette(mode)
        }
        val jkAnak = intent?.getStringExtra("jkAnak")
        return palette(fromChildGender(jkAnak))
    }

    fun putThemeExtra(intent: Intent, mode: AppThemeMode): Intent =
        intent.putExtra(EXTRA_THEME_MODE, mode.name)

    fun applyActivityTheme(activity: Activity): ThemePalette {
        val p = resolve(activity.intent)
        activity.setTheme(p.styleRes)
        return p
    }

    fun roundedFill(context: Context, @ColorRes fillColor: Int, radiusDp: Float): GradientDrawable =
        GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = dp(context, radiusDp)
            setColor(ContextCompat.getColor(context, fillColor))
        }

    fun roundedOutline(
        context: Context,
        @ColorRes strokeColor: Int,
        radiusDp: Float = 12f,
        strokeDp: Float = 1.5f,
        @ColorRes fillColor: Int? = null,
    ): GradientDrawable = GradientDrawable().apply {
        shape = GradientDrawable.RECTANGLE
        cornerRadius = dp(context, radiusDp)
        setStroke(dp(context, strokeDp).toInt().coerceAtLeast(1), ContextCompat.getColor(context, strokeColor))
        setColor(if (fillColor != null) ContextCompat.getColor(context, fillColor) else Color.TRANSPARENT)
    }

    fun cardSurface(
        context: Context,
        palette: ThemePalette,
        radiusDp: Float = 20f,
    ): GradientDrawable = roundedOutline(
        context = context,
        strokeColor = palette.border,
        radiusDp = radiusDp,
        strokeDp = 1f,
        fillColor = R.color.white,
    )

    fun bottomRoundedFill(context: Context, @ColorRes fillColor: Int, radiusDp: Float = 24f): GradientDrawable {
        val r = dp(context, radiusDp)
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadii = floatArrayOf(0f, 0f, 0f, 0f, r, r, r, r)
            setColor(ContextCompat.getColor(context, fillColor))
        }
    }

    fun loadAvatar(imageView: ImageView, url: String?, palette: ThemePalette, paddingDp: Float = 12f) {
        val ctx = imageView.context
        if (!url.isNullOrBlank()) {
            imageView.setPadding(0, 0, 0, 0)
            imageView.imageTintList = null
            Glide.with(ctx).load(url).centerCrop().into(imageView)
        } else {
            val pad = dp(ctx, paddingDp).toInt()
            imageView.setPadding(pad, pad, pad, pad)
            imageView.setImageResource(R.drawable.app_person)
            imageView.imageTintList = palette.colorStateList(ctx, palette.primary)
            imageView.setBackgroundColor(palette.softSurfaceColor(ctx))
        }
    }

    fun styleBottomNav(bottomNav: BottomNavigationView, palette: ThemePalette) {
        val ctx = bottomNav.context
        val states = arrayOf(
            intArrayOf(android.R.attr.state_checked),
            intArrayOf(-android.R.attr.state_checked),
        )
        val colors = intArrayOf(
            palette.primaryColor(ctx),
            palette.darkHintColor(ctx),
        )
        val stateList = ColorStateList(states, colors)
        bottomNav.setBackgroundColor(ContextCompat.getColor(ctx, R.color.white))
        bottomNav.itemIconTintList = stateList
        bottomNav.itemTextColor = stateList
        bottomNav.itemActiveIndicatorColor = palette.colorStateList(ctx, palette.softSurface)
        disableSoundEffects(bottomNav)
    }

    fun disableSoundEffects(view: View) {
        view.isSoundEffectsEnabled = false
        if (view is ViewGroup) {
            for (i in 0 until view.childCount) {
                disableSoundEffects(view.getChildAt(i))
            }
        }
    }

    fun statusBadgeColors(context: Context, statusText: String): Pair<Int, Int> {
        val lower = statusText.lowercase()
        return when {
            lower.contains("sangat") || lower.contains("buruk") || lower.contains("obesitas") ->
                ContextCompat.getColor(context, R.color.statusAlertBg) to
                    ContextCompat.getColor(context, R.color.statusAlertText)
            lower.contains("normal") || lower.contains("baik") ->
                ContextCompat.getColor(context, R.color.statusGoodBg) to
                    ContextCompat.getColor(context, R.color.statusGoodText)
            else ->
                ContextCompat.getColor(context, R.color.statusWarnBg) to
                    ContextCompat.getColor(context, R.color.statusWarnText)
        }
    }

    fun formatFriendlyAge(years: Int, months: Int, days: Int): String = when {
        years == 0 && months == 0 && days == 0 -> "Baru Lahir"
        years == 0 && months == 0 -> "$days Hari"
        years == 0 -> "$months Bulan $days Hari"
        months == 0 -> "$years Tahun"
        else -> "$years Tahun $months Bulan"
    }

    fun confirmDialog(
        context: Context,
        title: String,
        message: String,
        positiveLabel: String,
        negativeLabel: String = "Batal",
        onConfirm: () -> Unit,
    ) {
        val dialog = AlertDialog.Builder(context)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton(positiveLabel) { _, _ -> onConfirm() }
            .setNegativeButton(negativeLabel, null)
            .show()
        dialog.window?.decorView?.let { disableSoundEffects(it) }
    }

    private fun dp(context: Context, value: Float): Float =
        TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, value, context.resources.displayMetrics)
}
