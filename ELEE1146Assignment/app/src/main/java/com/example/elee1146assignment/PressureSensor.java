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

public class PressureSensor extends AppCompatActivity implements SensorEventListener {
    private TextView textsens;
    private SensorManager sensorTemp;
    private Sensor pressureSensor;
    private boolean isPressureSensAvailable;
    private boolean isButtonClicked = false;
    private boolean isButtonClicked2 = false;
    private float sensor_value;
    Button button3, button4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pressuresensor);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);

        textsens = findViewById(R.id.textView);
        sensorTemp = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isButtonClicked = true;
                isButtonClicked2 = false;
            }
        });
        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isButtonClicked2 = true;
                isButtonClicked = false;
            }
        });

        if (sensorTemp.getDefaultSensor(Sensor.TYPE_PRESSURE) != null)
        {
            pressureSensor = sensorTemp.getDefaultSensor(Sensor.TYPE_PRESSURE);
            isPressureSensAvailable = true;
        }
        else{
            textsens.setText("Pressure Sensor is not Available");
            isPressureSensAvailable = false;
        }
    }
    @Override
    public void onSensorChanged(SensorEvent sensorEvent) {
        sensor_value = sensorEvent.values[0];

        if(isButtonClicked == true){
            textsens.setText(sensor_value*0.001 +" bar");
        }
        else if(isButtonClicked2 == true){
            textsens.setText(sensor_value +" hPa");
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isPressureSensAvailable){
            sensorTemp.registerListener(this,pressureSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isPressureSensAvailable){
            sensorTemp.unregisterListener(this);
        }
    }
}