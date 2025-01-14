package com.dailylife.madcodesall;

import android.Manifest;
import android.app.Activity;
import android.app.Notification;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.drm.DrmStore;
import android.os.Bundle;
import android.provider.Telephony;
import android.telephony.SmsManager;
import android.telephony.SmsMessage;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program57 extends AppCompatActivity {


    SmsManager smg;
    EditText number, message;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_program57);


        requestPermissions(new String[]{Manifest.permission.SEND_SMS}, 101);

        number = findViewById(R.id.number);
        message = findViewById(R.id.message);

        smg = SmsManager.getDefault();
        findViewById(R.id.sendbtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendsms();
            }
        });

        IntentFilter filter = new IntentFilter();
        filter.addAction(Telephony.Sms.Intents.SMS_RECEIVED_ACTION);
        registerReceiver(new MySMSReceiver(), filter);

    }


    public void sendsms() {
        smg.sendTextMessage(number.getText().toString(), null, message.getText().toString(), null, null);
        Toast.makeText(getApplicationContext(), "SMS Sent", Toast.LENGTH_SHORT).show();
        number.setText("");
        message.setText("");
    }

    private class MySMSReceiver extends BroadcastReceiver {


        @Override
        public void onReceive(Context context, Intent intent) {

            Bundle b = intent.getExtras();
            Object[] smsobj = (Object[]) b.get("pdus");
            for (Object sms : smsobj) {

                SmsMessage msg = SmsMessage.createFromPdu((byte[]) sms);

                Toast.makeText(getApplicationContext(), "Sms Received From: " + msg.getOriginatingAddress(), Toast.LENGTH_LONG).show();
            }

        }
    }


}