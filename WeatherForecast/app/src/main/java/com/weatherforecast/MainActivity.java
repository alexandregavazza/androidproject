package com.weatherforecast;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.provider.Settings;
import android.support.v4.app.ActivityCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

import static android.location.LocationManager.GPS_PROVIDER;

public class MainActivity extends AppCompatActivity {
    private TextView txtLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d("M ACT/ONCREATE", "CALLING...");
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // FORCE TO GO TO CELLPHONE SETTINGS TO CHANGE GPS PERMISSION
        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
        startActivity(intent);

        txtLocation = (TextView) findViewById(R.id.txtLocation);

        LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        LocationListener GPSLocationListener = new GPSLocationListener();

        try {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                // TODO: Consider calling
                //    ActivityCompat#requestPermissions
                // here to request the missing permissions, and then overriding
                //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                //                                          int[] grantResults)
                // to handle the case where the user grants the permission. See the documentation
                // for ActivityCompat#requestPermissions for more details.
                Log.d("M ACT/ONCREATE", "GPS ACCESS DISABLED.");
            } else {
                Log.d("M ACT/ONCREATE", "GPS ACCESS ENABLED.");
            }

            locationManager.requestLocationUpdates(GPS_PROVIDER, 5000, 10, GPSLocationListener);
        }
        catch (Exception ex) {
            Log.d("M ACT/ONCREATE/ONCREATE", "ERROR: " + ex.getMessage());
        }
        finally {
            Log.d("M ACT/ONCREATE/ONCREATE", "LOCATION IS DONE.");
        }

        Log.d("M ACT/ONCREATE", "TERMINATED...");
    }

    public class GPSLocationListener implements LocationListener {
        public String latitude = "";
        public String longitude = "";

        @Override
        public void onLocationChanged(Location location) {
            Log.d("M ACT/ONLOCATIONCHANGE", "CALLING...");
            latitude = Double.toString(location.getLatitude());
            longitude = Double.toString(location.getLongitude());

            String gpsResult = "Location: \n[LAT] " + latitude + " / [LNG] " + longitude;
            txtLocation.setText(gpsResult);

            Log.d("GPS LISTENER", latitude + " / " + longitude);
            Log.d("M ACT/ONLOCATIONCHANGE", "TERMINATED...");
        }

        @Override
        public void onStatusChanged(String s, int i, Bundle bundle) {

        }

        @Override
        public void onProviderEnabled(String s) {

        }

        @Override
        public void onProviderDisabled(String s) {

        }
    }
}
