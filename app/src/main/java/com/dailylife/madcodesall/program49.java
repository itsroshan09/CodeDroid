package com.dailylife.madcodesall;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program49 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program49);

        SensorManager smg = (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        Sensor light = smg.getDefaultSensor(Sensor.TYPE_LIGHT);
        ImageView iv = findViewById(R.id.iv);

        smg.registerListener(new SensorEventListener() {
            @Override
            public void onSensorChanged(SensorEvent event) {

                if (event.values[0] >= 600) {
                    iv.setImageResource(R.drawable.bulbon);
                } else {
                    iv.setImageResource(R.drawable.bulboff);
                }
            }

            @Override
            public void onAccuracyChanged(Sensor sensor, int accuracy) {

            }
        }, light, SensorManager.SENSOR_DELAY_NORMAL);

    }
}