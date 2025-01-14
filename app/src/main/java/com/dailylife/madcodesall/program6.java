package com.dailylife.madcodesall;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program6 extends AppCompatActivity {

    LinearLayout f1, f2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program6);

        f1 = findViewById(R.id.f1);
        f2 = findViewById(R.id.f2);


    }

    public void next(View v) {
        f1.setVisibility(View.GONE);
        f2.setVisibility(View.VISIBLE);
    }

    public void previous(View v) {
        f2.setVisibility(View.GONE);
        f1.setVisibility(View.VISIBLE);
    }
}