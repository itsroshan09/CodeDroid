package com.dailylife.madcodesall;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Timer;
import java.util.TimerTask;

public class program59 extends AppCompatActivity {


    ProgressBar pb1;
    int i = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program59);

        pb1 = findViewById(R.id.pb);


        Handler handler = new Handler();
        Timer t = new Timer();
        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                handler.post(new Runnable() {
                                 @Override
                                 public void run() {
                                     i++;
                                     pb1.setProgress(i);


                                 }


                             }
                );

            }

        };

        t.schedule(tt, 0, 100);

    }
}