package com.example.multitasking;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Wifi extends AppCompatActivity {

    Button onButton, offButton, b1;
    WifiManager wifiManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wifi);

        onButton = findViewById(R.id.onButton);
        offButton = findViewById(R.id.offButton);
        b1 = findViewById(R.id.button9);
        wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);

        onButton.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                Toast.makeText(this, "Open WiFi Settings to turn ON WiFi", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS));
            } else {
                if (!wifiManager.isWifiEnabled()) {
                    wifiManager.setWifiEnabled(true);
                    Toast.makeText(this, "WiFi turned ON", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "WiFi already ON", Toast.LENGTH_SHORT).show();
                }
            }
        });

        offButton.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                Toast.makeText(this, "Open WiFi Settings to turn OFF WiFi", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS));
            } else {
                if (wifiManager.isWifiEnabled()) {
                    wifiManager.setWifiEnabled(false);
                    Toast.makeText(this, "WiFi turned OFF", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "WiFi already OFF", Toast.LENGTH_SHORT).show();
                }
            }
        });

        b1.setOnClickListener(v -> {
            Intent i = new Intent(Wifi.this, Allfunctionpage.class);
            startActivity(i);
            finish();
        });
    }
}
