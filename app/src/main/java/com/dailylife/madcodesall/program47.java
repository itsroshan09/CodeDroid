package com.dailylife.madcodesall;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program47 extends AppCompatActivity {


    Vibrator vb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program47);


        vb = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        findViewById(R.id.btn2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                vibrate2();
            }
        });
    }

    public void vibrate1(View v) {
        vb.vibrate(2000);
    }

    public void vibrate2() {
        long[] vbarray = {100, 200, 300};
        vb.vibrate(vbarray, -1);

        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(vbarray[0] + vbarray[1] + vbarray[2]);
            } catch (Exception e) {
                e.printStackTrace();
            }
            vb.vibrate(vbarray, -1);
        }
    }


}