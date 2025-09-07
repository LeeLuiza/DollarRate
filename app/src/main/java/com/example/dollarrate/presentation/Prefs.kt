package com.example.dollarrate.presentation

import android.content.Context
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class Prefs @Inject constructor(
    @ApplicationContext context: Context
) {
    private val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    fun saveThreshold(value: String) {
        prefs.edit {
            putString("threshold", value)
        }
    }

    fun getThreshold(): String {
        return prefs.getString("threshold", "75").toString()
    }
}