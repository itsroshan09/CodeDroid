package com.dailylife.madcodesall;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class program37 extends AppCompatActivity {

    private Button playButton;
    private Button pauseButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program37);

        playButton = findViewById(R.id.btn1);
        pauseButton = findViewById(R.id.btn2);

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                play();
            }
        });

        pauseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pause();
            }
        });
    }

    private void play() {
        Intent i = new Intent(getApplicationContext(), MyService.class);
        startService(i);
        playButton.setEnabled(false);
        pauseButton.setEnabled(true);
    }

    private void pause() {
        Intent i = new Intent(getApplicationContext(), MyService.class);
        stopService(i);
        pauseButton.setEnabled(false);
        playButton.setEnabled(true);
    }

    public static class MyService extends Service {
        private MediaPlayer mediaPlayer;

        @Override
        public int onStartCommand(Intent intent, int flags, int startId) {
            mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.mysong);

            mediaPlayer.start();
            return super.onStartCommand(intent, flags, startId);
        }

        @Nullable
        @Override
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override
        public void onDestroy() {
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            super.onDestroy();
        }
    }
}
