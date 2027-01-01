package com.example.android_programs;

import android.content.ContentValues;
import android.content.Intent;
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

public class forget_password extends AppCompatActivity {
EditText etEmail,etPassword,etConfirmPassword;
Button btnChangePass;
SQLiteDatabase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);
        View root = findViewById(R.id.main);
        SystemBarUtils.applySystemBarInsets(root);

        etEmail=findViewById(R.id.etEmail);
        etPassword=findViewById(R.id.etPassword);
        etConfirmPassword=findViewById(R.id.etConfirmPassword);
        btnChangePass=findViewById(R.id.btnChagePass);

        db=openOrCreateDatabase(C._Db,MODE_PRIVATE,null);
        db.execSQL("CREATE TABLE IF NOT EXISTS " + C._Table_Users + "(" + C._Field_UserId + " INTEGER PRIMARY KEY AUTOINCREMENT," + C._Field_UserName + " VARCHAR(20)," + C._Field_UserEmail + " VARCHAR(50)," + C._Field_UserMobile + " VARCHAR(10)," + C._Field_UserPassword + " VARCHAR(20))");

        btnChangePass.setOnClickListener(v->{
            String email=etEmail.getText().toString();
            String password=etPassword.getText().toString();
            String confirmPass=etConfirmPassword.getText().toString();

            if (email.isEmpty()) {
                etEmail.setError("Enter Email");
                etEmail.requestFocus();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Enter Valid Email");
                etEmail.requestFocus();
                return;
            }
            if (password.isEmpty()) {
                etPassword.setError("Enter Password");
                etPassword.requestFocus();
                return;
            }
            if (password.length() < 8) {
                etPassword.setError("Password length must be equal to greater than 8");
                etPassword.requestFocus();
                return ;
            }
            if (confirmPass.isEmpty()) {
                etConfirmPassword.setError("Enter ConfirmPassword");
                etConfirmPassword.requestFocus();
                return ;
            }
            if (!confirmPass.equals(password)) {
                etConfirmPassword.setError("Password Not Match");
                etConfirmPassword.requestFocus();
                return ;
            }

            Cursor cursor=db.query(C._Table_Users,new String[]{C._Field_UserId},C._Field_UserEmail+"=?",new String[]{email},null,null,null);
            if(cursor.getCount()>0){
                ContentValues values=new ContentValues();
                values.put(C._Field_UserPassword,password);

                cursor.moveToNext();
                String id=Integer.toString(cursor.getInt(0));
               int row=db.update(C._Table_Users,values,C._Field_UserId+"=?",new String[]{id});
               if(row>0){
                   Toast.makeText(forget_password.this,"Password Changed",Toast.LENGTH_LONG).show();
                    Intent i=new Intent(forget_password.this, login.class);
                    startActivity(i);
                    finish();
               }
            }
            else {
                Toast.makeText(forget_password.this,"Account Not Exist",Toast.LENGTH_LONG).show();
            }
        });
    }
}