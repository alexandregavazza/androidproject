package com.weatherforecast;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Build;
import android.support.annotation.RequiresApi;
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
import java.util.function.Predicate;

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
    private List<City> SQLLocations = new ArrayList<City>();


    private class City
    {
        private int _cityId;
        private String _cityName;
        private String _lat;
        private String _lng;
        private String _countryCode;

        public City(int cityId, String cityName)
        {
            _cityId = cityId;
            _cityName = cityName;
        }

        public City(int cityId, String cityName, String lat, String lng)
        {
            _cityId = cityId;
            _cityName = cityName;
            _lat = lat;
            _lng = lng;
            //_countryCode = countryCode;
        }

        public int CityId()
        {
            return _cityId;
        }

        public String CityName()
        {
            return _cityName;
        }

        public String Lat()
        {
            return _lat;
        }

        public String Lng()
        {
            return _lng;
        }

        public String CountryCode()
        {
            return _countryCode;
        }

        public void CityId(int cityId)
        {
            _cityId = cityId;
        }

        public void CityName(String cityName)
        {
            _cityName = cityName;
        }

        public void Lat(String lat)
        {
            _lat = lat;
        }

        public void Lng(String lng)
        {
            _lng = lng;
        }

        public void CountryCode(String countryCode)
        {
            _countryCode = countryCode;
        }
    }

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
                boolean checked = false;

                Log.d("ChooseCity/DELETE CITY", "Count: " + count);
                for(int i=0; i<count; i++) {
                    CheckBox chkCitySelected = (CheckBox) ll.getChildAt(i);
                    String cityId = String.valueOf(chkCitySelected.getId());

                    Log.d("ChooseCity/DELETE CITY", (String) "ID: " + cityId + " / Label: " + chkCitySelected.getText());
                    Log.d("ChooseCity/DELETE CITY", String.valueOf(chkCitySelected.isChecked()));

                    if (chkCitySelected.isChecked()) {
                        checked = true;
                        Integer isDeleted =  myDB.deleteData(cityId);
                        Log.d("ChooseCity/DELETE CITY", "DATA DELETED: " + isDeleted);
                    }
                }

                if (!checked)
                    Toast.makeText(ChooseCity.this, "Choose at least one city", Toast.LENGTH_LONG).show();
            }
        });

        _btnViewWeatherCity.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                int count = ll.getChildCount();
                int qtyCheckd = 0;

                for(int i = 0; i < count; i++) {
                    CheckBox chkCitySelected = (CheckBox) ll.getChildAt(i);

                    Log.d("ChooseCity/VIEW WEATHER", (String) "ID: " + chkCitySelected.getId() + " / Label: " + chkCitySelected.getText());
                    Log.d("ChooseCity/VIEW WEATHER", String.valueOf(chkCitySelected.isChecked()));

                    if (chkCitySelected.isChecked()) {
                        qtyCheckd++;
                    }
                }

                City selectedCity = (City)SQLLocations.stream().filter(f -> ((City) f).CityId() == 9).findFirst().orElse(null);

                if (selectedCity != null)
                    Log.d("ChooseCity/VIEW WEATHER", selectedCity.CityName() + " / " + selectedCity.CityId() + " / " + selectedCity.Lat() + " / " + selectedCity.Lng());
                else
                    Log.d("ChooseCity/VIEW WEATHER", "NULL VALUE");

                if (qtyCheckd == 0)
                    Toast.makeText(ChooseCity.this, "Choose one city", Toast.LENGTH_LONG).show();
                else if (qtyCheckd == 1) {
                    Toast.makeText(ChooseCity.this, "CITY SELECTED", Toast.LENGTH_LONG).show();

                    Intent intent = new Intent(ChooseCity.this, MainActivity.class);
                    intent.putExtra("id", selectedCity.CityId()); // Set your ID as a Intent Extra
                    intent.putExtra("name", selectedCity.CityName()); // Set your ID as a Intent Extra
                    intent.putExtra("lat", selectedCity.Lat()); // Set your ID as a Intent Extra
                    intent.putExtra("lng", selectedCity.Lng()); // Set your ID as a Intent Extra
                    startActivity(intent);
                }
                else
                    Toast.makeText(ChooseCity.this, "Choose only one city", Toast.LENGTH_LONG).show();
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
                for (int f = 0 ; f < PossibleLocations.size(); f++) {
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
        for (int i=0 ; i < SQLLocations.size(); i++) {//Add the four in four because I want to show only the City name!!!!!
            cb = new CheckBox(this);
            cb.setId(SQLLocations.get(i).CityId());
            cb.setText(SQLLocations.get(i).CityName());
            //cb.setLinkTextColor(Color.parseColor("#ff0000"));
            //cb.setTextColor(Color.parseColor("#ff8000"));
            //cb.setTextAppearance(this, R.style.CheckBoxTheme);
            //cb.setTextAppearance(this, R.style.Widget_AppCompat_Button_Colored);

            ll3.addView(cb);
            cb.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(cb.isChecked()){
                        /// CODIGO RETIRADO TEMPORARIAMENTE
                    }else{
                        /// CODIGO RETIRADO TEMPORARIAMENTE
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
    private List<City> GetSQLLocationsSQL() {
        //All Locations From SQLite
        Cursor res = myDB.getAllData();
        int DBsize = res.getCount();

        ArrayList<City> CityList = new ArrayList<City>();
        Log.d("CHOOSE CITY/GetSQLLoc", "DBSize " + DBsize);

        String City = "";
        int count = 1;
        while(res.moveToNext()){
            //CityList.add(new City(res.getInt(0), (String)res.getString(1)));
            CityList.add(new City(res.getInt(0), (String)res.getString(1), (String)res.getString(2), (String)res.getString(3)));
            Log.d("CHOOSE CITY/GetSQLLoc", "i(" + count + "): " + res.getInt(0) + " / " + res.getString(1));

            /*CityList.add(res.getString(0));
            CityList.add(res.getString(1));
            CityList.add(res.getString(2));
            CityList.add(res.getString(3));*/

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