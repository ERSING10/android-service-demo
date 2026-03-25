package com.example.servicedemo;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;

public class ForegroundService extends Service {
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Android 8 ve üzeri için bildirim kanalı oluşturmak zorunlu
        createNotificationChannel();

        Notification notification = new NotificationCompat.Builder(this, "CHANNEL_ID")
                .setContentTitle("Foreground Servis")
                .setContentText("Servis şu an ön planda çalışıyor.")
                .setSmallIcon(android.R.drawable.ic_dialog_info) // Android'in kendi varsayılan ikonlarından biri
                .build();

        // Servisi ön plana alır ve bildirimi sisteme sabitler
        startForeground(1, notification);
        return START_NOT_STICKY;
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel serviceChannel = new NotificationChannel(
                    "CHANNEL_ID", "Foreground Service Channel", NotificationManager.IMPORTANCE_DEFAULT
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(serviceChannel);
            }
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}