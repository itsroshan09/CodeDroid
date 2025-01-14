package com.dailylife.madcodesall;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class actvityresult extends AppCompatActivity implements View.OnClickListener {


    int number1, number2;
    TextView et1, et2;
    Button btn, btn2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actvityresult);


        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        btn = findViewById(R.id.addbtn);
        btn2 = findViewById(R.id.subbtn);

        Intent i = getIntent();
        number1 = i.getIntExtra("num1", 0);
        number2 = i.getIntExtra("num2", 0);

        et1.setText("Number 1: " + number1);
        et2.setText("Number 2: " + number2);

        btn.setOnClickListener(this);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent resulti = new Intent();
                resulti.putExtra("result", number1 - number2);
                setResult(RESULT_OK, resulti);
                finish();
            }
        });


    }

    public void onClick(View v) {

        Intent resulti = new Intent();
        resulti.putExtra("result", number1 + number2);
        setResult(RESULT_OK, resulti);
        finish();

    }
}