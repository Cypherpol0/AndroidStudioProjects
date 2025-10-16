package com.example.elee1146assignment;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import java.util.ArrayList;
import java.util.List;

public class SelectSensor extends AppCompatActivity {
    Spinner spinner;
    List list_sense;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_sensor);

        spinner = (Spinner) findViewById(R.id.spinner);
        list_sense = new ArrayList<>();
        list_sense.add(0,"CHOOSE:");
        list_sense.add("Temperature Sensor");
        list_sense.add("Humidity Sensor");
        list_sense.add("Pressure Sensor");
        list_sense.add("Light Sensor");
        list_sense.add("Proximity Sensor");


        ArrayAdapter arrayAdapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,list_sense);
        spinner.setAdapter(arrayAdapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (spinner.getSelectedItem().toString().equals("CHOOSE")){

                }
                else if (spinner.getSelectedItem().toString().equals("Temperature Sensor")){
                    startActivity(new Intent(SelectSensor.this, TempSensor.class));
                }
                else if(spinner.getSelectedItem().toString().equals("Humidity Sensor")){
                    startActivity(new Intent(SelectSensor.this, HumiditySensor.class));
                }
                else if(spinner.getSelectedItem().toString().equals("Pressure Sensor")){
                    startActivity(new Intent(SelectSensor.this, PressureSensor.class));
                }
                else if(spinner.getSelectedItem().toString().equals("Light Sensor")){
                    startActivity(new Intent(SelectSensor.this, LightSensor.class));
                }
                else if(spinner.getSelectedItem().toString().equals("Proximity Sensor")){
                    startActivity(new Intent(SelectSensor.this, ProximitySensor.class));
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }
}