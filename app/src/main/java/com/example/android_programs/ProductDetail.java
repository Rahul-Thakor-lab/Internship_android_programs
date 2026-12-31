package com.example.android_programs;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProductDetail extends AppCompatActivity {
ImageView productImage;
TextView productName,productDiscountPrice,productOriginalPrice,productDiscription;
AppConstants C;
SQLiteDatabase db;
SharedPreferences sp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_product_detail);

        productImage = findViewById(R.id.img_product);
        productName = findViewById(R.id.product_name);
        productDiscountPrice=findViewById(R.id.product_discount_price);
        productOriginalPrice=findViewById(R.id.product_original_price);
        productDiscription=findViewById(R.id.product_desc);

        C=new AppConstants();
        sp=getSharedPreferences(C._SharedPref_File,MODE_PRIVATE);
        int productId=sp.getInt(C._Field_ProductId,0);
//Log.e("==Name",sp.getString(C._Field_ProductName,"xyz"));
//        Log.e("==Image",sp.getString(C._Field_ProductImage,"xyz"));

        productName.setText(sp.getString(C._Field_ProductName,""));
        productImage.setImageResource(Integer.parseInt(sp.getString(C._Field_ProductImage,"0")));
        productDiscription.setText(sp.getString(C._Field_ProductDescription,""));
        productOriginalPrice.setText(""+sp.getInt(C._Field_ProductOrignalPrice,0));
        productDiscountPrice.setText(""+sp.getInt(C._Field_ProductDiscountPrice,0));
    }
}