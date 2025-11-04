package com.example.toaster_157

import android.app.Application
import android.view.Gravity
import com.hjq.toast.Toaster

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        Toaster.init(this)
        Toaster.setGravity(Gravity.CENTER)
        Toaster.setView(R.layout.toast_custom)
    }
}