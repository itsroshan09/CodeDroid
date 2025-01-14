package com.dailylife.madcodesall;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        SharedPreferences spf=getSharedPreferences("record",MODE_PRIVATE);
        SharedPreferences.Editor spe=spf.edit();
        if(spf.getInt("login",0)==1){

            startActivity(new Intent(this,MainActivity.class));
        }
        else{
            startActivity(new Intent(this,loginactivity.class));
        }

        finish();

    }
}