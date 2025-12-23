package com.example.myapplication

import android.app.Application
import com.stripe.android.PaymentConfiguration

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        PaymentConfiguration.init(
            this,
            "_strip_secret_key!"
        )
    }
}