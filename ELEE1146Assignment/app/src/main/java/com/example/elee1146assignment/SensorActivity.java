package com.example.elee1146assignment;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import java.util.List;


public class SensorActivity extends AppCompatActivity {
    private TextView textview;
    private SensorManager sensorManager;
    private List<Sensor> deviceSensors;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sensor);

        textview = findViewById(R.id.textView);
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        deviceSensors = sensorManager.getSensorList(Sensor.TYPE_ALL);

        //textview.setText(deviceSensors.toString());

        printSensors();
    }

    private void printSensors() {
        for(Sensor sensor : deviceSensors){
            textview.setText(textview.getText()+"\n"+sensor.getName());
        }
    }
}