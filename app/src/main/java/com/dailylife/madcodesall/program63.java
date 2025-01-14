package com.dailylife.madcodesall;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program63 extends AppCompatActivity {

    EditText num1, num2;
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_program63);


        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        tv = findViewById(R.id.tv);

        findViewById(R.id.addbtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tv.setText("Addition: " + (Integer.parseInt(num1.getText().toString()) + Integer.parseInt(num2.getText().toString())));
            }
        });


        findViewById(R.id.subbtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tv.setText("Subtraction: " + (Integer.parseInt(num1.getText().toString()) - Integer.parseInt(num2.getText().toString())));
            }
        });
        findViewById(R.id.mulbtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tv.setText("Multiplication: " + (Integer.parseInt(num1.getText().toString()) * Integer.parseInt(num2.getText().toString())));
            }
        });
        findViewById(R.id.divbtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tv.setText("Division: " + (Integer.parseInt(num1.getText().toString()) / Integer.parseInt(num2.getText().toString())));
            }
        });


    }
}