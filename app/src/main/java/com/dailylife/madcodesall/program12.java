package com.dailylife.madcodesall;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;

public class program12 extends AppCompatActivity {

    ImageView iv;
    int i = 0;
    ImageButton imgbtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program12);
        iv=findViewById(R.id.img1);
        imgbtn=findViewById(R.id.imgbtn);
        imgbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (i % 2 == 0)
                    iv.setImageResource(R.drawable.roshan);
                else
                    iv.setImageResource(R.drawable.android);

                i++;
            }
        });


    }
}