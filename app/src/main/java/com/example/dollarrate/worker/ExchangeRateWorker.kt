package com.example.dollarrate.worker

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.dollarrate.R
import com.example.dollarrate.di.PrefsEntryPoint
import com.example.dollarrate.di.ValuteHistoryUseCaseEntryPoint
import com.example.dollarrate.domain.usecases.ValuteHistoryUseCase
import com.example.dollarrate.domain.entity.ResultRate
import com.example.dollarrate.domain.util.DateUtils
import com.example.dollarrate.domain.util.extensions.toRealDouble
import com.example.dollarrate.presentation.Prefs
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import kotlin.jvm.java

class ExchangeRateWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    private val useCase: ValuteHistoryUseCase by lazy {
        EntryPointAccessors.fromApplication(
            context.applicationContext,
            ValuteHistoryUseCaseEntryPoint::class.java
        ).valuteHistoryUseCase()
    }

    private val prefs: Prefs by lazy {
        EntryPointAccessors.fromApplication(
            context.applicationContext,
            PrefsEntryPoint::class.java
        ).prefs()
    }

    override suspend fun doWork(): Result {

        try{
            val rate = useCase.getQuotes(DateUtils.getCurrentDate())
            val dollar = prefs.getThreshold().toDoubleOrNull()

            if (rate is ResultRate.Success) {
                val dollars = rate.data.valute
                val dollarToday = dollars.firstOrNull { it.id == "R01235" }?.value?.toRealDouble()

                if (dollarToday != null && dollar != null) {
                    if (dollarToday > dollar) {
                        showNotification(dollarToday)
                    }
                }
            }
            return Result.success()
        } catch (e: Exception) {
            Log.e("ExchangeRateWorker", "Worker failed", e)
            return Result.retry()
        }

    }

    private fun showNotification(count: Double) {
        val notificationId = 1
        val channelId = "dollar_channel"
        val context = applicationContext

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                return
            }
        }

        val manager = NotificationManagerCompat.from(context)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Dollar exchange rate",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            manager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, channelId)
            .setContentTitle("The dollar exchange rate has increased")
            .setContentText("It's a dollar now - $count")
            .setSmallIcon(R.drawable.ic_dollar)
            .setAutoCancel(true)
            .build()

        manager.notify(notificationId, notification)
    }
}