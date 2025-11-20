package com.devshakil.mgi.prefmanager

interface AppPreference {
    companion object {

        const val TOKEN = "token"
        const val FCM_TOKEN = "fcmtoken"
        const val USERID = "user_id"
        const val USERNAME = "USERNAME"
        const val FNAME = "fname"
        const val USERLAT = "userlat"
        const val USERLONG = "userlong"
        const val USERTYPE="utype"
        const val LOCALIZATION = "localization"

    }
    fun setNamer(key: String,value: String?)
    fun getName(key: String):String?
    fun setUserName(key: String,value: String?)
    fun getUserName(key: String):String?
    fun setUserID(key: String,value: Int?)
    fun getUserID(key: String):Int?
    fun setuserLat(key: String,value: String?)
    fun getuserLat(key: String):String?
    fun setuserLong(key: String,value: String?)
    fun getuserLong(key: String):String?
    fun setUserType(key: String,value: String?)
    fun getUserType(key: String):String?
    fun setString(key: String, value: String)
    fun getString(key: String): String?
    fun setInt(key: String, value: Int)
    fun getInt(key: String): Int?
    fun setBoolean(key: String, value: Boolean)
    fun getBoolean(key: String): Boolean?
    fun setToken(key: String, value: String?)
    fun getToken(key: String): String?
    fun setFcmToken(key: String, value: String?)
    fun getFcmToken(key: String): String?
    fun setLocaleSelected(key: String,value: String?)
    fun getSelectedLocale(key: String):String?

    fun setPunchLog(key: String,value: Boolean)
    fun getPunchLog(key: String):Boolean


}