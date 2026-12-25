package com.skidotrack.skidotrack.network

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun saveSession(token: String, user: UserDto) {
        prefs.edit()
            .putString(KEY_TOKEN, token)
            .apply()
        updateUser(user)
    }

    fun updateUser(user: UserDto) {
        prefs.edit()
            .putString(KEY_USER_ID, user.id)
            .putBoolean(KEY_IS_USER, user.isUser)
            .putBoolean(KEY_IS_CHECK, user.isCheck)
            .putString(KEY_GENDER, user.jenisKelamin)
            .putString(KEY_STATUS, user.status)
            .putString(KEY_NAME, user.namaLengkap)
            .putString(KEY_PHOTO, user.fotoOrtu)
            .apply()
    }

    fun saveSelectedChildId(childId: String?) {
        prefs.edit().putString(KEY_SELECTED_CHILD_ID, childId).apply()
    }

    fun getSelectedChildId(): String? = prefs.getString(KEY_SELECTED_CHILD_ID, null)

    fun getToken(): String? = prefs.getString(KEY_TOKEN, null)

    fun isLoggedIn(): Boolean = !getToken().isNullOrBlank()

    fun isUser(): Boolean = prefs.getBoolean(KEY_IS_USER, true)

    fun isCheck(): Boolean = prefs.getBoolean(KEY_IS_CHECK, false)

    fun getUserGender(): String = prefs.getString(KEY_GENDER, "Laki-laki") ?: "Laki-laki"

    fun clear() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREFS_NAME = "skidotrack_session"
        private const val KEY_TOKEN = "token"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_IS_USER = "is_user"
        private const val KEY_IS_CHECK = "is_check"
        private const val KEY_GENDER = "jenis_kelamin"
        private const val KEY_STATUS = "status"
        private const val KEY_NAME = "nama_lengkap"
        private const val KEY_PHOTO = "foto_ortu"
        private const val KEY_SELECTED_CHILD_ID = "selected_child_id"
    }
}
