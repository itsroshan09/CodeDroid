package com.dailylife.madcodesall;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.location.*;

import java.io.IOException;
import java.util.List;


public class program54 extends AppCompatActivity {

    TextView tv1, tv2;
    LocationManager lmg;
    ProgressBar pb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program54);

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) ==
                PackageManager.PERMISSION_DENIED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_COARSE_LOCATION,
                            Manifest.permission.ACCESS_FINE_LOCATION}, 101);

        }
        tv1 = findViewById(R.id.tv);
        tv2 = findViewById(R.id.tv2);
        pb = findViewById(R.id.pb);

        lmg = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        lmg.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 0, 0, new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {

                tv1.setText("Latitude: " + location.getLatitude() + "\nLongitude: " + location.getLongitude());
                Geocoder gc = new Geocoder(getApplicationContext());

                try {

                    // Reverse Geocoding
                    List<Address> lc = gc.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                    for (Address ad : lc) {
                        tv2.setText("AddressLine: " + ad.getAddressLine(0) + "\nPostal Code: " + ad.getPostalCode() + "\nCountry: " + ad.getCountryName() + "\nAdmin Area: " + ad.getAdminArea());
                        pb.setVisibility(View.GONE);
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        });


    }
}