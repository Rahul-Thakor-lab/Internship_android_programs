package com.example.android_programs;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class create_account extends AppCompatActivity {

    EditText etName, etEmail, etMobile, etPassword, etConfirmPassword;
    Button btnSignUp;
    TextView tvLoginlink;
    SharedPreferences sp;
    SharedPreferences.Editor spEd;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);
        View root = findViewById(R.id.main);
        SystemBarUtils.applySystemBarInsets(root);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etMobile = findViewById(R.id.etMobile);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        tvLoginlink = findViewById(R.id.tvLoginlink);
        btnSignUp = findViewById(R.id.btnSignUp);

        sp = getSharedPreferences(C._SharedPref_File, MODE_PRIVATE);
        spEd = sp.edit();
        db = openOrCreateDatabase(C._Db, MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS " + C._Table_Users + "(" + C._Field_UserId + " INTEGER PRIMARY KEY AUTOINCREMENT," + C._Field_UserName + " VARCHAR(20)," + C._Field_UserEmail + " VARCHAR(50)," + C._Field_UserMobile + " VARCHAR(10)," + C._Field_UserPassword + " VARCHAR(20))");


        tvLoginlink.setOnClickListener(v -> {
            Intent i = new Intent(create_account.this, login.class);
            startActivity(i);
        });


        btnSignUp.setOnClickListener(v -> {

            String Name = etName.getText().toString();
            String Email = etEmail.getText().toString();
            String Mobile = etMobile.getText().toString();
            String Password = etPassword.getText().toString();
            String ConfirmPassword = etConfirmPassword.getText().toString();

            if(!validation(Name, Email, Mobile, Password, ConfirmPassword)){return;}
            Cursor cursor=db.query(C._Table_Users,new String[]{C._Field_UserId},C._Field_UserEmail+"=? OR "+C._Field_UserMobile+"=?",new String[]{Email,Mobile},null,null,null);
            if(cursor.getCount()>0){Toast.makeText(create_account.this,"Account Already Created",Toast.LENGTH_LONG).show(); return;}


            ContentValues values = new ContentValues();
            values.put(C._Field_UserName, Name);
            values.put(C._Field_UserEmail, Email);
            values.put(C._Field_UserMobile, Mobile);
            values.put(C._Field_UserPassword, Password);
            long rowCount = db.insert(C._Table_Users, null, values);

            if (rowCount > 0) {
                Toast.makeText(create_account.this, "Successfull account created", Toast.LENGTH_SHORT).show();

                Cursor cur = db.query(C._Table_Users, new String[]{C._Field_UserId}, C._Field_UserMobile + "=?", new String[]{Mobile}, null, null, null);

                if (cur.getCount() > 0) {
                    cur.moveToNext();
                    String id = Integer.toString(cur.getInt(0));

                    spEd.putString(C._Key_Id, id);
                    spEd.putString(C._Key_Name, Name);
                    spEd.putString(C._Key_Email, Email);
                    spEd.putString(C._Key_Mobile, Mobile);
                    spEd.putString(C._Key_Password, Password);

                    spEd.apply();
                    cur.close();
                    db.close();
                    Intent i = new Intent(create_account.this, DashBoard.class);
                    startActivity(i);
                    finish();
                } else {Toast.makeText(create_account.this, "user id fetching error", Toast.LENGTH_SHORT).show();}
            }
            else{
                Toast.makeText(create_account.this, "Account create Error", Toast.LENGTH_SHORT).show();
            }
        });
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