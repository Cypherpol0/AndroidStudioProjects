package com.example.elee1146assignment;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

public class PhoneInfoActivity extends AppCompatActivity {
    private TextView makeModel;
    private TextView battery;

    private BroadcastReceiver batteryLevelReciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            int level =intent.getIntExtra(BatteryManager.EXTRA_LEVEL, 0);
            battery.setText("Current Battery level:" + String.valueOf(level)+"%");
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phone_info);

        makeModel = (TextView) findViewById(R.id.makeModel);

        makeModel.setText(
                "MAKE: " + Build.MANUFACTURER + "\n"
                + "BRAND: " + Build.BRAND + "\n"
                + "MODEL: " + Build.MODEL + "\n"
                + "HARDWARE: " + Build.HARDWARE + "\n"
        );

        battery = (TextView) findViewById(R.id.batteryLevel);
        this.registerReceiver(this.batteryLevelReciever,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
    }
}