package com.example.elee1146assignment;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

public class HumiditySensor extends AppCompatActivity implements SensorEventListener {
    private TextView textsens;
    private SensorManager sensorTemp;
    private Sensor humidSensor;
    private boolean isHumidSensAvailable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_humiditysensor);

        textsens = findViewById(R.id.textView);
        sensorTemp = (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        if (sensorTemp.getDefaultSensor(Sensor.TYPE_RELATIVE_HUMIDITY) != null)
        {
            humidSensor = sensorTemp.getDefaultSensor(Sensor.TYPE_RELATIVE_HUMIDITY);
            isHumidSensAvailable = true;
        }
        else{
            textsens.setText("Humidity Sensor is not Available");
            isHumidSensAvailable = false;
        }
    }

    @Override
    public void onSensorChanged(SensorEvent sensorEvent) {
        textsens.setText(sensorEvent.values[0]+" %");
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isHumidSensAvailable){
            sensorTemp.registerListener(this,humidSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isHumidSensAvailable){
            sensorTemp.unregisterListener(this);
        }
    }
}