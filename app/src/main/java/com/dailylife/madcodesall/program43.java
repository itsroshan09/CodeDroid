package com.dailylife.madcodesall;

import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;

public class program43 extends AppCompatActivity {

    MediaPlayer mp;
    Button play, pause;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program43);

        play = findViewById(R.id.playbtn);
        pause = findViewById(R.id.pausebtn);

        mp = new MediaPlayer();
        try {
            mp.setDataSource("https://www.pagalworld.com.sb/files/download/id/67123");
            mp.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mp.prepare();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }


    public void playsong(View v) {

        mp.start();
        play.setEnabled(false);
        pause.setEnabled(true);
    }

    public void pausesong(View v) {

        mp.pause();
        play.setEnabled(true);
        pause.setEnabled(false);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        mp.stop();
    }
}