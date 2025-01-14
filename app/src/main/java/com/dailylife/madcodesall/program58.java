package com.dailylife.madcodesall;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program58 extends AppCompatActivity {

    String str = "";
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program58);


        tv = findViewById(R.id.tv);


    }

    public void handler(View v) {
        int id = v.getId();
        if (id == R.id.btn0) {
            str += "0";
        }
        if (id == R.id.btn1) {
            str += "1";
        }
        if (id == R.id.btn2) {
            str += "2";
        }
        if (id == R.id.btn3) {
            str += "3";
        }
        if (id == R.id.btn4) {
            str += "4";
        }
        if (id == R.id.btn5) {
            str += "5";
        }
        if (id == R.id.btn6) {
            str += "6";
        }
        if (id == R.id.btn7) {
            str += "7";
        }
        if (id == R.id.btn8) {
            str += "8";
        }
        if (id == R.id.btn9) {
            str += "9";
        }
        if (id == R.id.submit) {
            tv.setText(str);
        }
        if (id == R.id.clear) {
            tv.setText("");
            str = "";
        }


    }

}