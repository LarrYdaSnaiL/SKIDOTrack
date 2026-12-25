package com.skidotrack.skidotrack.ui

import android.content.Context
import android.content.Intent
import com.skidotrack.skidotrack.activities.DataAnakActivity
import com.skidotrack.skidotrack.activities.HomeActivity
import com.skidotrack.skidotrack.activities.HomeAdminActivity
import com.skidotrack.skidotrack.activities.IsiDataActivity
import com.skidotrack.skidotrack.network.ApiService
import com.skidotrack.skidotrack.network.ChildDto
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.network.UserDto

object AppNavigator {

    fun childHomeIntent(context: Context, child: ChildDto): Intent =
        Intent(context, HomeActivity::class.java).apply {
            putExtra("childId", child.id)
            putExtra("namaAnak", child.namaLengkap)
            putExtra("jkAnak", child.jenisKelamin)
            AppTheme.putThemeExtra(this, AppTheme.fromChildGender(child.jenisKelamin))
        }

    fun childHomeIntent(
        context: Context,
        childId: String,
        namaAnak: String?,
        jkAnak: String?,
    ): Intent = Intent(context, HomeActivity::class.java).apply {
        putExtra("childId", childId)
        putExtra("namaAnak", namaAnak)
        putExtra("jkAnak", jkAnak)
        AppTheme.putThemeExtra(this, AppTheme.fromChildGender(jkAnak))
    }

    suspend fun resolveAuthenticatedIntent(
        context: Context,
        api: ApiService,
        session: SessionManager,
        user: UserDto,
    ): Intent {
        if (!user.isUser) {
            return Intent(context, HomeAdminActivity::class.java).also {
                AppTheme.putThemeExtra(it, AppThemeMode.NEUTRAL)
            }
        }
        if (!user.isCheck) {
            return Intent(context, IsiDataActivity::class.java)
        }

        val children = runCatching { api.listChildren().children }.getOrElse { emptyList() }
        if (children.isEmpty()) {
            session.saveSelectedChildId(null)
            return Intent(context, DataAnakActivity::class.java)
        }

        val savedId = session.getSelectedChildId()
        val autoChild = when {
            children.size == 1 -> children.first()
            !savedId.isNullOrBlank() -> children.firstOrNull { it.id == savedId }
            else -> null
        }

        return if (autoChild != null) {
            session.saveSelectedChildId(autoChild.id)
            childHomeIntent(context, autoChild)
        } else {
            Intent(context, DataAnakActivity::class.java)
        }
    }
}
