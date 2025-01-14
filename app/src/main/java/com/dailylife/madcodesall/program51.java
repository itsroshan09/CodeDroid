package com.dailylife.madcodesall;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program51 extends AppCompatActivity {

    ImageView iv;
    Animation anim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_program51);


        iv = findViewById(R.id.iv);


    }


    public void translate(View v) {
        anim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.translate);
        iv.startAnimation(anim);
    }

    public void rotate(View v) {
        anim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.rotate);
        iv.startAnimation(anim);
    }

    public void scale(View v) {
        anim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.scale);
        iv.startAnimation(anim);
    }

    public void fade(View v) {
        anim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade);
        iv.startAnimation(anim);
    }


}