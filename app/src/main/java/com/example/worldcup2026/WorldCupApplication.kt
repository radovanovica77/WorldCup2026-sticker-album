package com.example.worldcup2026

import android.app.Application
import com.example.worldcup2026.data.local.seed.DatabaseSeeder
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.google.firebase.analytics.FirebaseAnalytics

@HiltAndroidApp
class WorldCupApplication : Application() {

    @Inject lateinit var seeder: DatabaseSeeder

    override fun onCreate() {
        super.onCreate()
        FirebaseAnalytics.getInstance(this)
        CoroutineScope(Dispatchers.IO).launch {
            seeder.seedIfEmpty()
        }
    }
}