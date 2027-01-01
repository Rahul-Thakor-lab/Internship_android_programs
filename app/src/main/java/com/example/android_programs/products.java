package com.example.android_programs;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class products extends AppCompatActivity {
    int[] prodId = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    int[] subId = {1, 1, 1, 2, 2, 2, 3, 3, 3};
    String[] name = {"Noise Aura", "Boat 120", "Airpodes Pro", "Noise Headphone", "Airpodes Max", "Sony Headphone", "One Plus", "Redmi", "Sony"};
    int[] image = {R.drawable.noiseaura, R.drawable.boat120, R.drawable.airpodspro2, R.drawable.noise, R.drawable.airpods_max, R.drawable.sony_headphones, R.drawable.oneplus, R.drawable.redmi, R.drawable.sony};

    String[] prodDesc = {"Noise Aura Prod Description", "Boat 120 Prod Description", "Airpodes Pro Prod Description", "Noise Headphone Prod Description", "Airpodes Max Prod Description", "Sony Headphone Prod Description", "One Plus Prod Description", "Redmi Prod Description", "Sony Prod Description"};
    int[] originalPrice = {1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000};
    int[] discountPrice = {800, 1800, 2800, 3800, 4800, 5800, 6800, 7800, 8800};

    RecyclerView rvProducts;
    ArrayList<ProductsList> arrayList;
    SQLiteDatabase db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_products);
        View root = findViewById(R.id.main);
        SystemBarUtils.applySystemBarInsets(root);

        rvProducts = findViewById(R.id.rvProducts);
        Intent intent = getIntent();
        String keySubCategoryId = intent.getStringExtra("keySubCategoryId");

        db = openOrCreateDatabase(C._Db, MODE_PRIVATE, null);
        String productTable = "CREATE TABLE IF NOT EXISTS " + C._Table_Products + "(" +
                C._Field_ProductId + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                C._Field_SubCategoryId + " INTEGER(3)," +
                C._Field_ProductName + " VARCHAR(30)," +
                C._Field_ProductImage + " VARCHAR(100)," +
                C._Field_ProductDescription + " VARCHAR(100)," +
                C._Field_ProductOrignalPrice + " INTEGER(3)," +
                C._Field_ProductDiscountPrice + " INTEGER(3))";
        db.execSQL(productTable);

        arrayList = new ArrayList<>();

        for (int i = 0; i < prodId.length; i++) {
            Cursor checkProductcursor = db.query(C._Table_Products, null, C._Field_ProductName + "=?", new String[]{name[i]}, null, null, null);
            if (checkProductcursor.getCount() == 0) {
                ContentValues values = new ContentValues();
                values.put(C._Field_ProductId, prodId[i]);
                values.put(C._Field_SubCategoryId, subId[i]);
                values.put(C._Field_ProductName, name[i]);
                values.put(C._Field_ProductImage, image[i]);
                values.put(C._Field_ProductDescription, prodDesc[i]);
                values.put(C._Field_ProductOrignalPrice, originalPrice[i]);
                values.put(C._Field_ProductDiscountPrice, discountPrice[i]);
                long rawCount = db.insert(C._Table_Products, null, values);

                if (rawCount == -1) {
                    Toast.makeText(products.this, "Product Insert error", Toast.LENGTH_SHORT).show();
                }
            }
        }

        Cursor curProducts = db.query(C._Table_Products, null, C._Field_SubCategoryId + "=?", new String[]{keySubCategoryId}, null, null, null);
        if (curProducts.getCount() > 0) {

            while (curProducts.moveToNext()) {
                ProductsList list = new ProductsList();
                list.setProductId(curProducts.getInt(0));
                list.setSubCategoryId(curProducts.getInt(1));
                list.setName(curProducts.getString(2));
                list.setImage(curProducts.getString(3));
                list.setDescription(curProducts.getString(4));
                list.setOriginalPrice(curProducts.getInt(5));
                list.setDiscountPrice(curProducts.getInt(6));
                arrayList.add(list);
            }
        }
        ProductAdapter adapter = new ProductAdapter(this, arrayList);
        rvProducts.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
        rvProducts.setAdapter(adapter);
    }
}