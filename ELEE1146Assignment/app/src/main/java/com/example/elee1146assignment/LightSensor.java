package com.example.elee1146assignment;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

public class LightSensor extends AppCompatActivity implements SensorEventListener {
    private TextView textsens;
    private SensorManager sensorTemp;
    private Sensor lightSensor;
    private boolean isLightSensAvailable;
    private float sensor_value;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lightsensor);

        textsens = findViewById(R.id.textView);
        sensorTemp = (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        if (sensorTemp.getDefaultSensor(Sensor.TYPE_LIGHT) != null)
        {
            lightSensor = sensorTemp.getDefaultSensor(Sensor.TYPE_LIGHT);
            isLightSensAvailable = true;
        }
        else{
            textsens.setText("Light Sensor is not Available");
            isLightSensAvailable = false;
        }
    }
    @Override
    public void onSensorChanged(SensorEvent sensorEvent) {
        sensor_value = sensorEvent.values[0];
        textsens.setText(sensor_value + " lx");
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isLightSensAvailable){
            sensorTemp.registerListener(this,lightSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isLightSensAvailable){
            sensorTemp.unregisterListener(this);
        }
    }
}