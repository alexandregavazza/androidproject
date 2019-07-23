package com.weatherforecast;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class ChooseCity extends AppCompatActivity {
    public Button btnDeleteCity = (Button) findViewById(R.id.btnDeleteCity);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_city);
        Button btnBack = (Button) findViewById(R.id.btnBack);
        Button btnNewCity = (Button) findViewById(R.id.btnNewCity);

        DeleteData();

        btnNewCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ChooseCity.this, FindCity.class));
            }
        });
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        btnDeleteCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

    }

    private void DeleteData() {
        btnDeleteCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /*Integer deletedRows = myDB.deleteData(editText_ID.getText().toString());

                if (deletedRows>0){Toast.makeText(ChooseCity.this, "Data Deleted", Toast.LENGTH_LONG).show();
                }
                else {
                    Toast.makeText(ChooseCity.this, "Data NOT Deleted", Toast.LENGTH_LONG).show();
                }*/
            }
        });
    }
}
