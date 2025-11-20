package com.devshakil.mgi

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.LifecycleObserver
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MyApp : Application(), LifecycleObserver {
    private val bidernotify = "BIDS"
    private val notificationDriver = "Driver"
    override fun onCreate() {
        super.onCreate()

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

        instance = this
//        FirebaseApp.initializeApp(this)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val channel1 = NotificationChannel(bidernotify,"Channel 1", NotificationManager.IMPORTANCE_NONE)
            channel1.description = "This is Higher Priority"

            val channel2 = NotificationChannel(notificationDriver,"Channel 2", NotificationManager.IMPORTANCE_DEFAULT)

            channel2.description = "THhis is defualt Priority"

            val manger = getSystemService(NOTIFICATION_SERVICE) as NotificationManager

            val channellist = ArrayList<NotificationChannel>()
            channellist.add(channel1)
            channellist.add(channel2)

            manger.createNotificationChannels(channellist)
        }
    }

    companion object{

        lateinit var instance: MyApp

    }

}