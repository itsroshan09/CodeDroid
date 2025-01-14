package com.dailylife.madcodesall;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program36 extends AppCompatActivity {

    TextView tv;
    MySMSReceiver receiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program36);

        tv = findViewById(R.id.tv);

        if (checkSelfPermission(Manifest.permission.RECEIVE_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECEIVE_SMS}, 100);
        }

        receiver = new MySMSReceiver();

    }

    @Override
    protected void onStart() {
        super.onStart();
        IntentFilter filter = new IntentFilter();
        filter.addAction(Telephony.Sms.Intents.SMS_RECEIVED_ACTION);
        registerReceiver(receiver, filter);
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(receiver);
    }

    public class MySMSReceiver extends BroadcastReceiver {


        @Override
        public void onReceive(Context context, Intent intent) {


            Bundle b = intent.getExtras();
            if (b != null) {
                Object[] smsobj = (Object[]) b.get("pdus");
                if (smsobj != null) {

                    for (Object sms : smsobj) {
                        SmsMessage message = SmsMessage.createFromPdu((byte[]) sms);
                        String number = message.getDisplayOriginatingAddress();
                        String msg = message.getDisplayMessageBody();
                        tv.setText(tv.getText() + "\n\n\nMobile Number: " + number + "\n Message: " + msg);
                        Log.d("Message", "Mobile Number: " + number + "\n Message: " + msg);
                    }
                }
            }
        }
    }

}