package com.dailylife.madcodesall;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program34 extends AppCompatActivity {

    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program34);


        tv = findViewById(R.id.tv);
        tv.setText(tv.getText().toString() + "\n\n onCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();
        tv.setText(tv.getText().toString() + "\n\n onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        tv.setText(tv.getText().toString() + "\n\n onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        tv.setText(tv.getText().toString() + "\n\n onPause()");
    }


    @Override
    protected void onRestart() {
        super.onRestart();
        tv.setText(tv.getText().toString() + "\n\n onRestart()");
    }


    @Override
    protected void onStop() {
        super.onStop();
        tv.setText(tv.getText().toString() + "\n\n onStop()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        tv.setText(tv.getText().toString() + "\n\n onDestroy()");
    }
}