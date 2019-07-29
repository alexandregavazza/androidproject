package com.weatherforecast;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class ChooseCity extends AppCompatActivity {
    DatabaseHelper myDB;
    private Button _btnDeleteCity;
    private Button _btnBackMain;
    private Button _btnAddNewCity;
    private Button _btnSearchCity;
    private Button _btnViewWeatherCity;
    private EditText _txtNewLocation;
    private RadioGroup rbg;
    private CheckBox cb;
    private RadioButton rb;
    private LinearLayout ll;
    private LinearLayout l2;
    private List<String> SQLLocations = new ArrayList<String>();
    private List<String> SelectedCity = new ArrayList<String>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_city);

        myDB = new DatabaseHelper(this);

        _btnDeleteCity = (Button) findViewById(R.id.btnDeleteCity);
        _btnBackMain = (Button) findViewById(R.id.btnBackMain);
        _btnAddNewCity = (Button) findViewById(R.id.btnAddNewCity);
        _btnSearchCity = (Button) findViewById(R.id.btnSearchCity);
        _btnViewWeatherCity = (Button) findViewById(R.id.btnViewWeatherCity);
        _txtNewLocation = (EditText)findViewById(R.id.txtNewLoacation);
        ll = findViewById(R.id.Lresult);
        l2 = findViewById(R.id.l2);
        rbg = new RadioGroup(this);

        //Clear List
        ll.removeAllViews();
        l2.removeAllViews();


        AddLocation();
        FillLocationsRecord();
       // DeleteData();
        _btnDeleteCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int count = ll.getChildCount();

                Log.d("ChooseCity/DELETE CITY", "Count: " + count);
                for(int i=0; i<count; i++) {

                    CheckBox chkCitySelected = (CheckBox) ll.getChildAt(i);
                    Log.d("ChooseCity/DELETE CITY", (String) chkCitySelected.getText());
                    //Log.d("ChooseCity/DELETE CITY", instanceof(chkCitySelected));
                    Log.d("ChooseCity/DELETE CITY", String.valueOf(chkCitySelected.isChecked()));
                    //do something with your child element
                }
            }
        });

        _btnSearchCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String NewLocation;
                NewLocation = _txtNewLocation.getText().toString();
                List<String> PossibleLocations = new ArrayList<String>();
                PossibleLocations = GetPossibleLocationsAPI(NewLocation);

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
    private void AddLocation() {
        _btnAddNewCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //boolean isInserted =  myDB.insertData("Vancouver","49.263849","-123.1310");
                boolean isInserted =  myDB.insertData("Toronto","43.70011","-79.4163");
                if(isInserted==true){
                    Toast.makeText(ChooseCity.this, "Data Inserted", Toast.LENGTH_LONG).show();
                }
                else{
                    Toast.makeText(ChooseCity.this, "Data NOT Inserted", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
    private void FillLocationsRecord() {

        //Get Locations already in the database

        LinearLayout ll3 = findViewById(R.id.Lresult);

        SQLLocations = GetSQLLocationsSQL();

        //Feed Second ListView
        for (int i=1 ; i < SQLLocations.size(); i=i+4) {//Add the four in four because I want to show only the City name!!!!!
            cb = new CheckBox(this);
            cb.setId(i);
            cb.setText(SQLLocations.get(i));
            //cb.setLinkTextColor(Color.parseColor("#ff0000"));
            //cb.setTextColor(Color.parseColor("#ff8000"));
            //cb.setTextAppearance(this, R.style.CheckBoxTheme);
            //cb.setTextAppearance(this, R.style.Widget_AppCompat_Button_Colored);

            ll3.addView(cb);
            cb.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(cb.isChecked()){
                        SelectedCity.add(cb.getText().toString());
                        Toast.makeText(ChooseCity.this, "Adicionou", Toast.LENGTH_LONG).show();

                    }else{
                        SelectedCity.add(cb.getText().toString());
                        Toast.makeText(ChooseCity.this, "Retirou", Toast.LENGTH_LONG).show();

                    }

                }
            });


        }
    }

    private void DeleteData() {

                Toast.makeText(ChooseCity.this, "H  E  R  E", Toast.LENGTH_LONG).show();


                //Check which cities are selected
                int i = SQLLocations.size();
                Toast.makeText(ChooseCity.this, i, Toast.LENGTH_LONG).show();



               /* Integer deletedRows = myDB.deleteData(editText_ID.getText().toString());

                if (deletedRows>0){Toast.makeText(ChooseCity.this, "Data Deleted", Toast.LENGTH_LONG).show();
                }
                else {
                    Toast.makeText(ChooseCity.this, "Data NOT Deleted", Toast.LENGTH_LONG).show();
                }*/

    }
    private ArrayList<String> GetPossibleLocationsAPI(String NewLocation ){
        //Get Locations from API returns an ArrayList


        ArrayList<String> CityList = new ArrayList<String>();
        Toast.makeText(ChooseCity.this, "Lista criada", Toast.LENGTH_LONG).show();
        CityList.add(NewLocation+"1");
        CityList.add(NewLocation+"2");
        CityList.add(NewLocation+"3");

        return CityList;

    }
    private List<String> GetSQLLocationsSQL() {

        //All Loctions From SQLite
        Cursor res = myDB.getAllData();
        int DBsize=res.getCount();

        ArrayList<String> CityList = new ArrayList<String>();
        Toast.makeText(ChooseCity.this, "DBSize "+DBsize, Toast.LENGTH_LONG).show();
        String City = "";
        int count = 1;
        while(res.moveToNext()){

            CityList.add(res.getString(0));
            CityList.add(res.getString(1));
            CityList.add(res.getString(2));
            CityList.add(res.getString(3));

//            City = "ID: "+res.getString(0)+ "City :"+res.getString(1);
  //          CityList.add(count + ": " + City);
            //buffer.append("Name Location :"+res.getString(1)+"\n");
            //buffer.append("Lat: "+res.getString(2)+"\n");
            //buffer.append("Long : "+res.getString(3)+"\n\n");
            count ++;
        }

        return CityList;
    }
}
