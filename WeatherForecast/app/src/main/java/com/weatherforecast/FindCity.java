package com.weatherforecast;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class FindCity extends AppCompatActivity {
    DatabaseHelper myDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_city);

        Button btnReturn = (Button)findViewById(R.id.btnReturn);
        Button btnAddCity = (Button) findViewById(R.id.btnAddCity);

        btnAddCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AddData();
            }
        });




        btnReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    public void AddData(){
     btnAddCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String city_name ="Rio de Janeiro";
                String Lat_loc="999";
                String Long_loc=""888";
                boolean isInserted =  myDB.insertData(txtNameLoc.getText().toString(),txtLatLocation.getText().toString(),txtLongLocation.getText().toString());
                if(isInserted==true){
                    Toast.makeText(MainActivity.this, "Data Inserted", Toast.LENGTH_LONG).show();
                }
                else{
                    Toast.makeText(MainActivity.this, "Data NOT Inserted", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

}
