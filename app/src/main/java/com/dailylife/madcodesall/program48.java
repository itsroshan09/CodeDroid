package com.dailylife.madcodesall;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class program48 extends AppCompatActivity {

    ListView lv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program48);


        lv = findViewById(R.id.lv);


        SensorManager smg = (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        List<Sensor> allsensors = smg.getSensorList(Sensor.TYPE_ALL);

        ArrayAdapter<Sensor> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, allsensors);
        lv.setAdapter(adapter);

    }
}