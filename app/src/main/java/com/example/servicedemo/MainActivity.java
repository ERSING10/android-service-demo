package com.example.servicedemo;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    BoundService myBoundService;
    boolean isBound = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // XMl baglantısı
        setContentView(R.layout.activity_main);

        // Android 13 ve üzeri için bildirim izni isteme
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
        }

        Button btnBackground = findViewById(R.id.btnBackground);
        Button btnBound = findViewById(R.id.btnBound);
        Button btnForeground = findViewById(R.id.btnForeground);

        //Background Servis
        btnBackground.setOnClickListener(v -> {
            Intent intent = new Intent(this, BackgroundService.class);
            startService(intent);
        });

        //Bound Servis
        Intent boundIntent = new Intent(this, BoundService.class);
        bindService(boundIntent, connection, Context.BIND_AUTO_CREATE);//oto olustur

        btnBound.setOnClickListener(v -> {
            if (isBound) {
                int num = myBoundService.getRandomNumber();
                Toast.makeText(this, "Bound Servisten gelen sayı: " + num, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Servise henüz bağlanılmadı.", Toast.LENGTH_SHORT).show();
            }
        });

        //Foreground Servis
        btnForeground.setOnClickListener(v -> {
            Intent intent = new Intent(this, ForegroundService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(intent);
            } else {
                startService(intent);
            }
        });
    }

    // Bound servis baglantı icin ServiceConnection nesnesi
    private final ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName className, IBinder service) {
            BoundService.LocalBinder binder = (BoundService.LocalBinder) service;
            myBoundService = binder.getService();
            isBound = true;
        }

        @Override
        public void onServiceDisconnected(ComponentName arg0) {
            isBound = false;
        }
    };
}