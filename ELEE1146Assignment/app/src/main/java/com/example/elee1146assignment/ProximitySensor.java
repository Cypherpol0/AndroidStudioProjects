package com.example.elee1146assignment;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ProximitySensor extends AppCompatActivity implements SensorEventListener {
    private TextView textsens;
    private SensorManager sensorTemp;
    private Sensor proxiSensor;
    private boolean isProxiSensAvailable;
    private boolean isButtonClicked;
    private boolean isButtonClicked2;
    private float sensor_value;
    Button button, button2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proximitysensor);
        button = findViewById(R.id.button7);
        button2 = findViewById(R.id.button8);

        textsens = findViewById(R.id.textView);
        sensorTemp = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isButtonClicked = true;
                isButtonClicked2 = false;
            }
        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isButtonClicked2 = true;
                isButtonClicked = false;
            }
        });

        if (sensorTemp.getDefaultSensor(Sensor.TYPE_PROXIMITY) != null)
        {
            proxiSensor = sensorTemp.getDefaultSensor(Sensor.TYPE_PROXIMITY);
            isProxiSensAvailable = true;
        }
        else{
            textsens.setText("Proximity Sensor is not Available");
            isProxiSensAvailable = false;
        }
    }
    @Override
    public void onSensorChanged(SensorEvent sensorEvent) {
        sensor_value = sensorEvent.values[0];

        if(isButtonClicked){
            textsens.setText(sensor_value*0.001 +" m");
        }
        if(isButtonClicked2){
            textsens.setText(sensor_value +" cm");
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isProxiSensAvailable){
            sensorTemp.registerListener(this,proxiSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isProxiSensAvailable){
            sensorTemp.unregisterListener(this);
        }
    }
}