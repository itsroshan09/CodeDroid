package com.dailylife.madcodesall;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class program42 extends AppCompatActivity {


    ImageView iv;
    Button btn;
    Bitmap bitmap;
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program42);

        iv = findViewById(R.id.iv);
        btn = findViewById(R.id.downloadbtn);
        tv = findViewById(R.id.tv);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                MyTask task = new MyTask();
                task.execute("Connecting To Server");
            }
        });


    }


    class MyTask extends AsyncTask<String, String, Bitmap> {

        HttpURLConnection conn;
        String url = "https://www.grownxtdigital.in/wp-content/uploads/2023/11/virat-kohli-century-birthday-record.jpg";

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            btn.setEnabled(false);

        }

        @Override
        protected Bitmap doInBackground(String... strings) {
            publishProgress(strings[0]);

            try {
                URL link = new URL(url);
                InputStream is = link.openStream();
                publishProgress("Connected To Server ");


                Thread.sleep(2000);

                bitmap = BitmapFactory.decodeStream(is);
                publishProgress("Download Complete");

                Thread.sleep(2000);


            } catch (Exception e) {

                Log.d("Exception", e.toString().trim());
            }
            return bitmap;
        }

        @Override
        protected void onProgressUpdate(String... values) {
            super.onProgressUpdate(values);
            tv.setText(values[0]);
        }

        @Override
        protected void onPostExecute(Bitmap bitmap2) {
            super.onPostExecute(bitmap2);
            btn.setEnabled(true);
            iv.setImageBitmap(bitmap2);


        }
    }
}