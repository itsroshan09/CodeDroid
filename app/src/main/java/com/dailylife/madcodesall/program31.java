package com.dailylife.madcodesall;

import android.Manifest;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class program31 extends AppCompatActivity {


    ActivityResultLauncher<Intent> acres = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult o) {
                    if (o.getResultCode() == RESULT_OK) {
                        Intent i = o.getData();
                        Bundle b = i.getExtras();
                        Bitmap bp = (Bitmap) b.get("data");
                        iv.setImageBitmap(bp);
                    }

                }
            });

    ImageView iv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program31);

        iv = findViewById(R.id.image);

        Button btn = findViewById(R.id.camerabtn);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                acres.launch(i);
            }
        });


        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, 101);


    }
}