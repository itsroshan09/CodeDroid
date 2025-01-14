package com.dailylife.madcodesall;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class program11 extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program11);
    }


    public void handler(View v) {
        String str = "";
        Button btn=findViewById(v.getId());
        String text=btn.getText().toString().trim();
        switch (text) {


            case "Button 1":
                str = "Button 1";
                break;
            case "Button 2":
                str = "Button 2";
                break;
            case "Button 3":
                str = "Button 3";
                break;
            case "Button 4":
                str = "Button 4";
                break;
            case "Button 5":
                str = "Button 5";
                break;
            default:
                str = "Invalid";
                break;
        }
        Toast.makeText(getApplicationContext(), str, Toast.LENGTH_SHORT).show();


    }
}