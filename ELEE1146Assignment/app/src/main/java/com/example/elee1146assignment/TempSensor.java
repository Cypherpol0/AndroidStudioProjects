package com.example.elee1146assignment;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;


public class TempSensor extends AppCompatActivity implements SensorEventListener {
    private TextView textsens, textView3;
    private SensorManager sensorTemp;
    private Sensor tempSensor;
    private boolean isTempSensAvailable;
    private boolean isButtonClicked = false;
    private boolean isButtonClicked2 = false;
    private boolean isActive;
    private float sensor_value;
    Button button, button2;
    Button startrec, stoprec;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tempsensor);
        button = findViewById(R.id.button7);
        button2 = findViewById(R.id.button8);
        startrec = (Button) this.findViewById(R.id.button5);
        stoprec = (Button) this.findViewById(R.id.button6);

        textView3 = (TextView) this.findViewById(R.id.textView3);
        textView3.setMovementMethod(new ScrollingMovementMethod());
        startrec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isActive = true;
                content();
            }
        });

        stoprec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isActive = false;
            }
        });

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


        if (sensorTemp.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE) != null)
        {
            tempSensor = sensorTemp.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);
            isTempSensAvailable = true;
        }
        else{
            textsens.setText("Temperature Sensor is not Available");
            isTempSensAvailable = false;
        }
    }

    @Override
    public void onSensorChanged(SensorEvent sensorEvent) {

        sensor_value = sensorEvent.values[0];

        if(isButtonClicked == true){
                textsens.setText(sensor_value + 273 +" °k");

            }
        if(isButtonClicked2 == true){
            textsens.setText(sensor_value +" °C");
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isTempSensAvailable){
            sensorTemp.registerListener(this,tempSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isTempSensAvailable){
            sensorTemp.unregisterListener(this);
        }
    }

    public void content() {
        //count++;


        if (isActive) {
            textView3.setText(textView3.getText() + "\n" + sensor_value );
            refresh(3000);
        }
    }

    private void refresh(int milliseconds){
        final Handler handler = new Handler();

        final Runnable runnable = new Runnable() {
            @Override
            public void run() {
                content();
            }
        };

        handler.postDelayed(runnable, milliseconds);
    }
}