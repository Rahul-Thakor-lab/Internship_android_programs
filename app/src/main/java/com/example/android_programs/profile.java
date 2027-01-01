package com.example.android_programs;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class profile extends AppCompatActivity {
    Button btnUpdateProfile, btnEditPrfile;
    EditText etName, etEmail, etMobile, etPassword, etConfirmPassword;
    SharedPreferences sp;
    SharedPreferences.Editor spEd;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_profile);
        View root = findViewById(R.id.main);
        SystemBarUtils.applySystemBarInsets(root);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etMobile = findViewById(R.id.etMobile);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnEditPrfile = findViewById(R.id.btnEditProfile);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);

        sp = getSharedPreferences(C._SharedPref_File, MODE_PRIVATE);
        spEd = sp.edit();
        db = openOrCreateDatabase(C._Db, MODE_PRIVATE, null);


        set_enable(false);
        etName.setText(sp.getString(C._Key_Name, ""));
        etEmail.setText(sp.getString(C._Key_Email, ""));
        etMobile.setText(sp.getString(C._Key_Mobile, ""));
        etPassword.setText(sp.getString(C._Key_Password, ""));


        btnEditPrfile.setOnClickListener(v -> {
            set_enable(true);
            etConfirmPassword.setText("");
            etConfirmPassword.setVisibility(View.VISIBLE);
            btnUpdateProfile.setVisibility(View.VISIBLE);
            btnEditPrfile.setVisibility(View.GONE);
        });

        btnUpdateProfile.setOnClickListener(v -> {
            String id = sp.getString(C._Key_Id, "");
            String Name = etName.getText().toString();
            String Email = etEmail.getText().toString();
            String Mobile = etMobile.getText().toString();
            String Password = etPassword.getText().toString();
            String ConfirmPassword = etConfirmPassword.getText().toString();

            if (!validation(Name, Email, Mobile, Password, ConfirmPassword)) {
                return;
            }

            set_enable(false);
            etConfirmPassword.setVisibility(View.GONE);
            btnEditPrfile.setVisibility(View.VISIBLE);
            btnUpdateProfile.setVisibility(View.GONE);

            ContentValues values = new ContentValues();
            values.put(C._Field_UserName, Name);
            values.put(C._Field_UserEmail, Email);
            values.put(C._Field_UserMobile, Mobile);
            values.put(C._Field_UserPassword, Password);
            int rowCount = db.update(C._Table_Users, values, C._Field_UserId + "=?", new String[]{id});

            if (rowCount > 0) {
                Toast.makeText(profile.this, "Successfull updated", Toast.LENGTH_SHORT).show();

                spEd.putString(C._Key_Name, Name);
                spEd.putString(C._Key_Email, Email);
                spEd.putString(C._Key_Mobile, Mobile);
                spEd.putString(C._Key_Password, Password);
                spEd.apply();
                db.close();

            } else {
                Toast.makeText(profile.this, "User Updation Error ", Toast.LENGTH_SHORT).show();
            }


        });
    }

    private void set_enable(Boolean b) {
        etName.setEnabled(b);
        etEmail.setEnabled(b);
        etMobile.setEnabled(b);
        etPassword.setEnabled(b);
    }

    private boolean validation(String Name, String Email, String Mobile, String Password, String ConfirmPassword) {
        if (Name.isEmpty()) {
            etName.setError("Enter Name");
            etName.requestFocus();
            return false;
        }

        if (Email.isEmpty()) {
            etEmail.setError("Enter Email");
            etEmail.requestFocus();
            return false;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(Email).matches()) {
            etEmail.setError("Enter Valid Email");
            etEmail.requestFocus();
            return false;
        }
        if (Mobile.isEmpty()) {
            etMobile.setError("Enter Mobile");
            etMobile.requestFocus();
            return false;
        }
        if (Mobile.length() != 10) {
            etMobile.setError("Enter Valid Mobile");
            etMobile.requestFocus();
            return false;
        }

        if (Password.isEmpty()) {
            etPassword.setError("Enter Password");
            etPassword.requestFocus();
            return false;
        }
        if (Password.length() < 8) {
            etPassword.setError("Password length must be equal to greater than 8");
            etPassword.requestFocus();
            return false;
        }
        if (ConfirmPassword.isEmpty()) {
            etConfirmPassword.setError("Enter ConfirmPassword");
            etConfirmPassword.requestFocus();
            return false;
        }
        if (!ConfirmPassword.equals(Password)) {
            etConfirmPassword.setError("Password Not Match");
            etConfirmPassword.requestFocus();
            return false;
        }
        return true;
    }
}