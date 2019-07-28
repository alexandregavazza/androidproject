package com.weatherforecast;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class ChooseCity extends AppCompatActivity {
    private Button _btnDeleteCity;
    private Button _btnBackMain;
    private Button _btnAddNewCity;
    private Button _btnSearchCity;
    private Button _btnViewWeatherCity;
    private EditText _txtNewLocation;
    private RadioGroup rbg;
    private CheckBox cb;
    private RadioButton rb;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_city);

        _btnDeleteCity = (Button) findViewById(R.id.btnDeleteCity);
        _btnBackMain = (Button) findViewById(R.id.btnBackMain);
        _btnAddNewCity = (Button) findViewById(R.id.btnAddNewCity);
        _btnSearchCity = (Button) findViewById(R.id.btnSearchCity);
        _btnViewWeatherCity = (Button) findViewById(R.id.btnViewWeatherCity);
        _txtNewLocation = (EditText)findViewById(R.id.txtNewLoacation);
        final LinearLayout ll = findViewById(R.id.Lresult);
        final LinearLayout l2 = findViewById(R.id.l2);
        rbg = new RadioGroup(this);

        //Clear List
        ll.removeAllViews();
        l2.removeAllViews();

        FillLocationsRecord();

        DeleteData();

        _btnSearchCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String NewLocation = "";
                NewLocation = _txtNewLocation.getText().toString();
                List<String> PossibleLocations = new ArrayList<String>();
                PossibleLocations = GetPossibleLocationsa(NewLocation);

                l2.removeAllViews();
                l2.addView(rbg);

                //Feed ListView
                for (int f=0 ; f < PossibleLocations.size(); f++) {
                    rb = new RadioButton(ChooseCity.this);
                    rb.setText(PossibleLocations.get(f));
                    rbg.addView(rb);
                }

            }
        });

        _btnBackMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void FillLocationsRecord() {

        LinearLayout ll3 = findViewById(R.id.Lresult);

        List<String> SQLLocations = new ArrayList<String>();
        SQLLocations = GetSQLLocations();
        //Feed Second ListView
        for (int i=0 ; i < SQLLocations.size(); i++) {
            cb = new CheckBox(ChooseCity.this);
            cb.setText(SQLLocations.get(i));
            ll3.addView(cb);
        }
    }

    private List<String> GetSQLLocations() {
        ArrayList<String> CityList = new ArrayList<String>();
        Toast.makeText(ChooseCity.this, "Lista criada", Toast.LENGTH_LONG).show();
        CityList.add("1");
        CityList.add("2");
        CityList.add("3");
        return CityList;
    }


    private void DeleteData() {
        _btnDeleteCity.setOnClickListener(new View.OnClickListener() {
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

    private ArrayList<String> GetPossibleLocationsa(String NewLocation ){
        //Get Locations API returns an ArrayList
        ArrayList<String> CityList = new ArrayList<String>();
        Toast.makeText(ChooseCity.this, "Lista criada", Toast.LENGTH_LONG).show();
        CityList.add(NewLocation+"1");
        CityList.add(NewLocation+"2");
        CityList.add(NewLocation+"3");

        return CityList;

    }
}
