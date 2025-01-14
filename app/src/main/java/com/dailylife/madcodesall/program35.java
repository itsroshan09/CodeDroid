package com.dailylife.madcodesall;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program35 extends AppCompatActivity {

    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program35);

        tv = findViewById(R.id.tv);

        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_SCREEN_ON);
        filter.addAction(Intent.ACTION_SCREEN_OFF);
        filter.addAction(Intent.ACTION_TIME_TICK);

        registerReceiver(new MyReceiver(), filter);


    }


    public class MyReceiver extends BroadcastReceiver {

        @Override
        public void onReceive(Context context, Intent intent) {


            if (intent.getAction().equals(Intent.ACTION_SCREEN_ON)) {
                tv.setText(tv.getText().toString() + " \n\n SCREEN ON EVENT OCCURS");

            }

            if (intent.getAction().equals(Intent.ACTION_SCREEN_OFF)) {
                tv.setText(tv.getText().toString() + " \n\n SCREEN OFF EVENT OCCURS");

            }

            if (intent.getAction().equals(Intent.ACTION_TIME_TICK)) {
                tv.setText(tv.getText().toString() + " \n\n TIME TICK EVENT (Time Changed) OCCURS");

            }
        }
    }
}
