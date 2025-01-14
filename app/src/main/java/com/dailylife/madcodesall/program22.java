package com.dailylife.madcodesall;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class program22 extends AppCompatActivity {
    Button b1, b2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program22);

        b1 = findViewById(R.id.showbtn);
        b2 = findViewById(R.id.button);


        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                LayoutInflater inflater = LayoutInflater.from(getApplicationContext());
                View view = inflater.inflate(R.layout.customtoast, null);
                TextView tv = view.findViewById(R.id.customtoasttext);
                tv.setText("This is Custom Toast \nBy Roshan Patil");

                Toast t = new Toast(getApplicationContext());
                t.setGravity(Gravity.BOTTOM, 0, 0);
                t.setDuration(Toast.LENGTH_SHORT);
                t.setView(view);
                t.show();

            }
        });


        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "This is Default Toast", Toast.LENGTH_LONG).show();
            }
        });
    }
}