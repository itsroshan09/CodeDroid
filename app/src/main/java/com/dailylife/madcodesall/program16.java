package com.dailylife.madcodesall;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;

public class program16 extends AppCompatActivity {
    Switch sw;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program16);

        sw = findViewById(R.id.sw);

        WifiManager wifi=(WifiManager)getSystemService(Context.WIFI_SERVICE);

        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    Toast.makeText(getApplicationContext(), "Wifi ON", Toast.LENGTH_SHORT).show();
                    wifi.setWifiEnabled(true);
                }
                else {

                    Toast.makeText(getApplicationContext(), "Wifi OFF", Toast.LENGTH_SHORT).show();
                    wifi.setWifiEnabled(false);
                }
            }});

    }
}