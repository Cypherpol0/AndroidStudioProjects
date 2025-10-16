package com.example.elee1146assignment;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

public class NextActivity extends AppCompatActivity {

    ImageButton imageButton9;
    ImageButton imageButton6;
    ImageButton imageButton8;
    ImageButton image_Button2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_next);

        imageButton9 = (ImageButton) findViewById(R.id.imageButton9);
        imageButton6 = (ImageButton) findViewById(R.id.imageButton6);
        imageButton8 = (ImageButton) findViewById(R.id.imageButton8);
        image_Button2 = (ImageButton) this.findViewById(R.id.image_button2);
        imageButton9.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Intent intentLoadSensorActivity = new Intent (NextActivity.this, SensorActivity.class);
                startActivity(intentLoadSensorActivity);
            }
        });

        imageButton6.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Intent intentLoadPhoneInfoActivity = new Intent (NextActivity.this, PhoneInfoActivity.class);
                startActivity(intentLoadPhoneInfoActivity);
            }
        });

        imageButton8.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Intent intentLoadSelectSensor = new Intent (NextActivity.this, SelectSensor.class);
                startActivity(intentLoadSelectSensor);
            }
        });

        image_Button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(NextActivity.this,UserManual.class));
            }
        });


    }
}