package com.weatherforecast;

import android.content.Intent;
import android.database.Cursor;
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
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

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
    private ArrayList<City> SQLLocations = new ArrayList<>();


    private class City
    {
        private int _cityId;
        private String _cityName;
        private Double _lat;
        private Double _lng;
        private String _countryCode;

        public City(int cityId, String cityName)
        {
            _cityId = cityId;
            _cityName = cityName;
        }

        public City(int cityId, String cityName, Double lat, Double lng)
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

        public Double Lat()
        {
            return _lat;
        }

        public Double Lng()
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

        public void Lat(Double lat)
        {
            _lat = lat;
        }

        public void Lng(Double lng)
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

        // *** DELETE CITY BUTTON *** //
        _btnDeleteCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int count = ll.getChildCount();
                boolean checked = false;

                Log.d("ChooseCity/DELETE CITY", "Count: " + count);
                for(int i = 0; i < count; i++) {
                    CheckBox chkCitySelected = (CheckBox) ll.getChildAt(i);
                    String cityId = String.valueOf(chkCitySelected.getId());

                    Log.d("ChooseCity/DELETE CITY", (String) "ID: " + cityId + " / Label: " + chkCitySelected.getText());
                    Log.d("ChooseCity/DELETE CITY", String.valueOf(chkCitySelected.isChecked()));

                    if (chkCitySelected.isChecked()) {
                        checked = true;
                        Integer isDeleted =  myDB.deleteData(cityId);
                        Log.d("ChooseCity/DELETE CITY", "DATA DELETED: " + isDeleted);

                        FillLocationsRecord();
                    }
                }

                if (!checked)
                    Toast.makeText(ChooseCity.this, "Choose at least one city", Toast.LENGTH_LONG).show();
            }
        });

        // *** VIEW WEATHER CITY BUTTON *** //
        _btnViewWeatherCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int count = ll.getChildCount();
                int qtyCheckd = 0;
                int lastIdChecked = -1;

                for(int i = 0; i < count; i++) {
                    CheckBox chkCitySelected = (CheckBox) ll.getChildAt(i);

                    Log.d("ChooseCity/VIEW WEATHER", (String) "ID: " + chkCitySelected.getId() + " / Label: " + chkCitySelected.getText());
                    Log.d("ChooseCity/VIEW WEATHER", String.valueOf(chkCitySelected.isChecked()));

                    if (chkCitySelected.isChecked()) {
                        qtyCheckd++;
                        lastIdChecked = chkCitySelected.getId();
                    }
                }

                City city = null;
                for (int i = 0; i < SQLLocations.size(); i++) {
                    if (SQLLocations.get(i).CityId() == lastIdChecked) {
                        city = SQLLocations.get(i);
                        break;
                    }
                }

                if (city != null)
                    Log.d("ChooseCity/VIEW WEATHER", city.CityName() + " / " + city.CityId() + " / " + city.Lat() + " / " + city.Lng());
                else
                    Log.d("ChooseCity/VIEW WEATHER", "City is NULL VALUE");

                if (qtyCheckd == 0)
                    Toast.makeText(ChooseCity.this, "Choose one city", Toast.LENGTH_LONG).show();
                else if (qtyCheckd == 1) {
                    Toast.makeText(ChooseCity.this, "CITY SELECTED", Toast.LENGTH_LONG).show();

                    Intent intent = new Intent(ChooseCity.this, MainActivity.class);
                    intent.putExtra("id", city.CityId()); // Set your ID as a Intent Extra
                    intent.putExtra("name", city.CityName()); // Set your ID as a Intent Extra
                    intent.putExtra("lat", city.Lat()); // Set your ID as a Intent Extra
                    intent.putExtra("lng", city.Lng()); // Set your ID as a Intent Extra

                    Log.d("ChooseCity/VIEW WEATHER", "LONG DA CITY " + city.Lng());

                    startActivity(intent);
                }
                else
                    Toast.makeText(ChooseCity.this, "Choose only one city", Toast.LENGTH_LONG).show();
            }
        });

        // *** SEARCH CITY BUTTON *** //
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

        // *** BACK MAIN CITY BUTTON *** //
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
                boolean isInserted =  myDB.insertData("Vancouver","49.263849","-123.1310", "CA");
                //boolean isInserted =  myDB.insertData("Toronto","43.70011","-79.4163", "CA");
                //boolean isInserted =  myDB.insertData("Rio de Janeiro","-22.90278","-43.2075", "BR");
                //boolean isInserted =  myDB.insertData("Salvador","-12.97111","-38.51083","BR");
                //boolean isInserted =  myDB.insertData("São Paulo","-23.5475","-46.63611","BR");
                //boolean isInserted =  myDB.insertData("Miami Beach","25.79065","-80.13005","US");
                //boolean isInserted =  myDB.insertData("New York","40.71427","-74.00597","US");


                Log.d("CHOOSE CITY/AddLocation", "isInserted: " + isInserted);

                if (isInserted == true){
                    Toast.makeText(ChooseCity.this, "Data Inserted", Toast.LENGTH_LONG).show();
                    FillLocationsRecord();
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
        ll3.removeAllViews();

        SQLLocations = GetSQLLocationsSQL();

        //Feed Second ListView
        for (int i=0 ; i < SQLLocations.size(); i++) {//Add the four in four because I want to show only the City name!!!!!
            cb = new CheckBox(this);
            cb.setId(SQLLocations.get(i).CityId());
            cb.setText(SQLLocations.get(i).CityName());
            //cb.setLinkTextColor(Color.parseColor("#ff0000"));
            //cb.setTextColor(Color.parseColor("#ff8000"));
            cb.setTextColor(Color.parseColor("#ffffff"));
            cb.setTextSize(15);
            //cb.setTextAppearance(this, R.style.CheckBoxTheme);
            //cb.setTextAppearance(this, R.style.Widget_AppCompat_Button_Colored);

            ll3.addView(cb);
        }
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
    private ArrayList<City> GetSQLLocationsSQL() {
        //All Locations From SQLite
        Cursor res = myDB.getAllData();
        int DBsize = res.getCount();

        ArrayList<City> CityList = new ArrayList<City>();
        Log.d("CHOOSE CITY/GetSQLLoc", "DBSize " + DBsize);

        String City = "";
        int count = 1;

        while(res.moveToNext()){
            CityList.add(new City(res.getInt(0), (String)res.getString(1), res.getDouble(2), res.getDouble(3)));
            Log.d("CHOOSE CITY/GetSQLLoc", "i(" + count + "): " + res.getInt(0) + " / " + res.getString(1));

            count++;
        }

        return CityList;
    }
}