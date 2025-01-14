package com.dailylife.madcodesall;

import android.content.Intent;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program33 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program33);

        ImageView iv=findViewById(R.id.iv);
        Intent i=getIntent();

        Bundle b=i.getExtras();
        if(b!=null) {
            Uri uri = (Uri) b.get("android.intent.extra.STREAM");
            iv.setImageURI(uri);
            findViewById(R.id.tp).setVisibility(View.GONE);
        }
    }
}