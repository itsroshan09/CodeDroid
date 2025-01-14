package com.dailylife.madcodesall;

import android.app.Fragment;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class program41 extends AppCompatActivity {

    FrameLayout frame;
    FragmentManager fmg;
    FragmentTransaction ftr;
    Button f1, f2, f3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program41);

        frame = findViewById(R.id.frame);
        fmg = getSupportFragmentManager();


        f1 = findViewById(R.id.frag1);
        f2 = findViewById(R.id.frag2);
        f3 = findViewById(R.id.frag3);


        f1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                frag1();
            }
        });
        f2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                frag2();
            }
        });
        f3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                frag3();
            }
        });


    }

    public void frag1() {
        ftr = fmg.beginTransaction();
        ftr.replace(R.id.frame, new Fragment1());
        ftr.commit();
    }

    public void frag2() {
        ftr = fmg.beginTransaction();
        ftr.replace(R.id.frame, new Fragment2());
        ftr.commit();
    }

    public void frag3() {
        ftr = fmg.beginTransaction();
        ftr.replace(R.id.frame, new Fragment3());
        ftr.commit();
    }
}