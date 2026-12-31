package com.example.android_programs;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    SharedPreferences sp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        AppConstants C=new AppConstants();
        sp = getSharedPreferences("UserData", MODE_PRIVATE);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {



                if (sp.getString(C._Key_Id, "").equals("")){

                    Intent i=new Intent(MainActivity.this, login.class);
                    startActivity(i);
                    finish();
                }
                else{
                    Intent i=new Intent(MainActivity.this, DashBoard.class);
                    startActivity(i);
                    finish();
                }
            }
        },3000);
    }

}