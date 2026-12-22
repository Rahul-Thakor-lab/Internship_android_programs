package com.example.android_programs;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashBoard extends AppCompatActivity {
    Button btnLogout, btnDelProfile,btnProfile,btnCategory,btnSubCategory;
    TextView tvWelcome;
    SharedPreferences sp;
    SQLiteDatabase db;
    SharedPreferences.Editor spEd;
    AppConstants C;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dash_board);

        btnLogout = findViewById(R.id.btnLogout);
        btnDelProfile = findViewById(R.id.btnDelProfile);
        btnProfile=findViewById(R.id.btnProfile);
        btnCategory=findViewById(R.id.btnCategory);
        btnSubCategory=findViewById(R.id.btnSubCategory);
        tvWelcome=findViewById(R.id.tvWelcome);

        Intent recvI = getIntent();
        String msg = recvI.getStringExtra("msg");
        if (msg != null) {
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        }

        C = new AppConstants();
        db = openOrCreateDatabase(C._Db, MODE_PRIVATE, null);
        sp = getSharedPreferences(C._SharedPref_File, MODE_PRIVATE);
        spEd = sp.edit();

        tvWelcome.setText("Welcome "+sp.getString(C._Key_Name,"User"));



        btnProfile.setOnClickListener(v->{
            Intent i = new Intent(DashBoard.this, profile.class);
            startActivity(i);
        });
        btnLogout.setOnClickListener(v -> {
            spEd.clear();
            spEd.apply();
            db.close();
            Toast.makeText(DashBoard.this, "Logout Sccessfully", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(DashBoard.this, login.class);
            startActivity(i);
            finish();
        });

        btnDelProfile.setOnClickListener(v -> {
            String id = sp.getString(C._Key_Id, null);
            if (id != null) {
                int row = db.delete(C._Table_Users, C._Field_UserId + "=?", new String[]{id});
                if (row > 0) {
                    spEd.clear();
                    spEd.apply();
                    db.close();
                    Toast.makeText(DashBoard.this, "User Account Deleted", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(DashBoard.this, login.class);
                    startActivity(i);
                    finish();
                }
            }
        });

        btnCategory.setOnClickListener(v->{
            Intent i = new Intent(DashBoard.this, Category.class);
            startActivity(i);

        });
        btnSubCategory.setOnClickListener(v->{
            Intent i = new Intent(DashBoard.this, subCategory.class);
            startActivity(i);

        });
    }
}