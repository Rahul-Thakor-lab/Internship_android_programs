package com.example.android_programs;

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
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class login extends AppCompatActivity {
    TextView tvForgetPassword, tvSignUp;
    EditText edEmail, edPassword;
    Button btnlogin;
    SharedPreferences sp;
    SharedPreferences.Editor spEd;
    SQLiteDatabase db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        View root = findViewById(R.id.main);
        SystemBarUtils.applySystemBarInsets(root);

        db = openOrCreateDatabase(C._Db, MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS " + C._Table_Users + "(" + C._Field_UserId + " INTEGER PRIMARY KEY AUTOINCREMENT," + C._Field_UserName + " VARCHAR(20)," + C._Field_UserEmail + " VARCHAR(50)," + C._Field_UserMobile + " VARCHAR(10)," + C._Field_UserPassword + " VARCHAR(20))");
        sp = getSharedPreferences(C._SharedPref_File, MODE_PRIVATE);
        spEd = sp.edit();

        tvForgetPassword = findViewById(R.id.tvForgotPassword);
        edEmail = findViewById(R.id.etEmail);
        edPassword = findViewById(R.id.etPassword);
        btnlogin = findViewById(R.id.btnLogIn);
        tvSignUp = findViewById(R.id.tvCreateAccount);

        btnlogin.setOnClickListener(v -> {
            String email = edEmail.getText().toString();
            String password = edPassword.getText().toString();

            if (email.isEmpty()) {
                edEmail.setError("Enter Email");
                edEmail.requestFocus();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edEmail.setError("Enter Valid Email");
                edEmail.requestFocus();
                return;
            }
            if (password.isEmpty()) {
                edPassword.setError("Enter Password");
                edPassword.requestFocus();
                return;
            }
            Cursor cur = db.query(C._Table_Users, null, C._Field_UserEmail + "=? AND " + C._Field_UserPassword + "=?", new String[]{email, password}, null, null, null);
            if (cur.getCount() > 0) {
                cur.moveToNext();
                String id = Integer.toString(cur.getInt(0));
                String resName = cur.getString(1);
                String resEmail = cur.getString(2);
                String resMobile = cur.getString(3);
                String resPassword = cur.getString(4);

                spEd.putString(C._Key_Id, id);
                spEd.putString(C._Key_Name, resName);
                spEd.putString(C._Key_Email, resEmail);
                spEd.putString(C._Key_Mobile, resMobile);
                spEd.putString(C._Key_Password, resPassword);
                spEd.apply();
                Intent i = new Intent(login.this, DashBoard.class);
                i.putExtra("msg", "Succsessfully Login");
                startActivity(i);
                finish();
            } else {
                Snackbar.make(
                        findViewById(android.R.id.content),
                        "Invalid Email or Password",
                        Snackbar.LENGTH_SHORT
                ).show();
            }

        });

        tvForgetPassword.setOnClickListener(v -> {
            Intent i = new Intent(login.this, forget_password.class);
            startActivity(i);
        });

        tvSignUp.setOnClickListener(v -> {
            Intent i = new Intent(login.this, create_account.class);
            startActivity(i);
        });
    }
}