package com.dailylife.madcodesall;

import android.Manifest;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class program45 extends AppCompatActivity {

    private static final int REQUEST_RECORD_AUDIO_PERMISSION = 101;
    private MediaRecorder recorder;
    private boolean isRecording = false;
    Button play, pause, start, stop;
    MediaPlayer mp = new MediaPlayer();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program45);


        play = findViewById(R.id.playbtn);
        pause = findViewById(R.id.pausebtn);
        start = findViewById(R.id.recordbtn);
        stop = findViewById(R.id.stopbtn);
        // Request RECORD_AUDIO permission if not granted
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, REQUEST_RECORD_AUDIO_PERMISSION);
        } else {
            setupRecorder();
        }

        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isRecording) {
                    setupRecorder();
                    startRecording();
                }
                pause.setEnabled(true);
                start.setEnabled(false);
                play.setEnabled(false);
                stop.setEnabled(false);

            }
        });


        pause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isRecording) {
                    stopRecording();
                    pause.setEnabled(false);
                    start.setEnabled(true);
                    play.setEnabled(true);
                    stop.setEnabled(false);

                }
            }
        });

        play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playRecording();
                pause.setEnabled(false);
                start.setEnabled(true);
                play.setEnabled(false);
                stop.setEnabled(true);
            }
        });

        stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopPlaying();
                pause.setEnabled(false);
                start.setEnabled(true);
                play.setEnabled(false);
                stop.setEnabled(false);
            }
        });
    }

    private void setupRecorder() {
        recorder = new MediaRecorder();
        recorder.setAudioSource(MediaRecorder.AudioSource.MIC);
        recorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
        recorder.setOutputFile("/storage/emulated/0/Download/myaudio.mp3");
        recorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
    }

    private void startRecording() {
        try {
            recorder.prepare();
            recorder.start();
            isRecording = true;
            displayToast("Recording Started");


        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void stopRecording() {
        if (isRecording) {
            recorder.stop();
            recorder.release();
            isRecording = false;
            displayToast("Recording Stopped");
        }
    }

    private void playRecording() {
        try {
            if (mp == null) {
                mp = new MediaPlayer();
            } else {
                mp.reset(); // Reset the MediaPlayer to its uninitialized state
            }
            mp.setDataSource("/storage/emulated/0/Download/myaudio.mp3");
            mp.prepare();
            mp.start();
            displayToast("Recording Playing");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private void stopPlaying() {
        if (mp != null) {
            mp.stop();
            mp.release();
            mp = null;
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_RECORD_AUDIO_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, setup recorder
                setupRecorder();
            } else {
                // Permission denied, handle accordingly (e.g., show a message to the user)
                Toast.makeText(this, "Permission denied to record audio", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public void displayToast(String msg) {
        Toast.makeText(getApplicationContext(), msg, Toast.LENGTH_SHORT).show();
    }
}
