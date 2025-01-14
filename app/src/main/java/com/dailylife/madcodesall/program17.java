package com.dailylife.madcodesall;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;

import java.util.Timer;
import java.util.TimerTask;

public class program17 extends AppCompatActivity {
    ProgressBar pb1, pb2;
    Handler handler = new Handler();
    int c = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program17);

        pb1=findViewById(R.id.pb1);
        pb2=findViewById(R.id.pb2);


        Timer t=new Timer();
        TimerTask tt=new TimerTask() {
            @Override
            public void run() {

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        pb1.setProgress(c);
                        pb2.setProgress(c);
                        c++;
                    }

                });
                if(c==100)
                    cancel();
            }

        };

        t.schedule(tt,0,100);

    }
}
