package com.devshakil.mgi.prefmanager

import android.content.Context
import com.devshakil.mgi.utils.PREFERENCE_NAME

import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AppPreferenceImpl @Inject constructor(@ApplicationContext private val context: Context) :
    AppPreference {

    private var preference = context.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE)
    private val editor = preference.edit()
    override fun setNamer(key: String, value: String?) {
        editor.putString(key, value)
        editor.apply()
    }

    override fun getName(key: String): String? {
        return preference.getString(key, "")
    }

    override fun setUserName(key: String, value: String?) {
        editor.putString(key, value)
        editor.apply()
    }

    override fun getUserName(key: String): String? {
        return preference.getString(key, "")
    }

    override fun setUserID(key: String, value: Int?) {
        if (value != null) {
            editor.putInt(key, value)
        }
        editor.apply()
    }

    override fun getUserID(key: String): Int {
        return preference.getInt(key, -1)
    }

    override fun setuserLat(key: String, value: String?) {
        if (value != null) {
            editor.putString(key, value)
        }
        editor.apply()
    }

    override fun getuserLat(key: String): String? {
        return preference.getString(key, "")
    }

    override fun setuserLong(key: String, value: String?) {
        if (value != null) {
            editor.putString(key, value)
        }
        editor.apply()
    }

    override fun getuserLong(key: String): String? {
        return preference.getString(key, "")
    }


    override fun setUserType(key: String, value: String?) {
        editor.putString(key, value)
        editor.apply()
    }

    override fun getUserType(key: String): String? {
        return preference.getString(key, "")
    }

    override fun setString(key: String, value: String) {
        editor.putString(key, value)
        editor.apply()
    }

    override fun getString(key: String): String? {
        return preference.getString(key, "")
    }

    override fun setInt(key: String, value: Int) {
        editor.putInt(key, value)
        editor.apply()
    }

    override fun getInt(key: String): Int? {
        return preference.getInt(key,0)
    }

    override fun setBoolean(key: String, value: Boolean) {

    }

    override fun getBoolean(key: String): Boolean? {
      return false
    }

    override fun setToken(key: String, value: String?) {
        editor.putString(key, value)
        editor.apply()
    }

    override fun getToken(key: String): String? {
        return preference.getString(key, "")
    }

    override fun setFcmToken(key: String, value: String?) {
        editor.putString(key, value)
        editor.apply()
    }

    override fun getFcmToken(key: String): String? {
        return preference.getString(key, "")
    }

    override fun setLocaleSelected(key: String, value: String?) {
        TODO("Not yet implemented")
    }

    override fun getSelectedLocale(key: String): String? {
        TODO("Not yet implemented")
    }

    override fun setPunchLog(key: String, value: Boolean) {
        TODO("Not yet implemented")
    }

    override fun getPunchLog(key: String): Boolean {
        TODO("Not yet implemented")
    }
}