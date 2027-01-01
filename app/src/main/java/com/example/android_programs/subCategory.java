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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class subCategory extends AppCompatActivity {
    int[] subcategoryIdArray = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    int[] categoryIdArray = {1, 1, 1, 2, 2, 2, 3, 3, 3};
    String[] subcategoryNameArray = {"Earbuds", "Headphones", "Mobile Phone",
            "Fiction", "Horror", "Novel",
            "Shirts", "Jeans", "T-shirts"};
    int[] subcategoryImageArray = {R.drawable.earbuds, R.drawable.headphone, R.drawable.mobile,
            R.drawable.shirt, R.drawable.jeans, R.drawable.thsirt,
            R.drawable.fiction, R.drawable.horror, R.drawable.novel};
    RecyclerView rv;

    SQLiteDatabase db;
    ArrayList<subCategoryList> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_sub_category);
        View root = findViewById(R.id.main);
        SystemBarUtils.applySystemBarInsets(root);

        rv = findViewById(R.id.rv);
        Intent intent = getIntent();
        String keyCategoryId = intent.getStringExtra("keyCategoryId");

        db = openOrCreateDatabase(C._Db, MODE_PRIVATE, null);
        String subCategoryTable = "CREATE TABLE IF NOT EXISTS " + C._Table_SubCategory + "(" + C._Field_SubCategoryId + " INTEGER PRIMARY KEY AUTOINCREMENT," + C._Field_CategoryId + " INTEGER(3)," + C._Field_SubCategoryName + " VARCHAR(20)," + C._Field_SubCategoryImage + " VARCHAR(100))";
        db.execSQL(subCategoryTable);

        for (int i = 0; i < subcategoryIdArray.length; i++) {
            Cursor checkCategoryCursor = db.query(C._Table_SubCategory, null, C._Field_SubCategoryName + "=?", new String[]{subcategoryNameArray[i]}, null, null, null);

            if (checkCategoryCursor.getCount() == 0) {
                ContentValues values = new ContentValues();
                values.put(C._Field_SubCategoryId, subcategoryIdArray[i]);
                values.put(C._Field_CategoryId, categoryIdArray[i]);
                values.put(C._Field_SubCategoryName, subcategoryNameArray[i]);
                values.put(C._Field_SubCategoryImage, subcategoryImageArray[i]);
                long rawCount = db.insert(C._Table_SubCategory, null, values);
                if (rawCount == -1) {
                    Toast.makeText(subCategory.this, "SubCategory Insert error", Toast.LENGTH_SHORT);

                }
            }

        }

        arrayList = new ArrayList<>();

        Cursor subCategory = db.query(C._Table_SubCategory, null, C._Field_CategoryId + "=?", new String[]{keyCategoryId}, null, null, null);
        if (subCategory.getCount() > 0) {
            while (subCategory.moveToNext()) {
                subCategoryList list = new subCategoryList();
                list.setSubCategoryId(subCategory.getInt(0));
                list.setCategoryId(subCategory.getInt(1));
                list.setName(subCategory.getString(2));
                list.setImage(subCategory.getInt(3));
                arrayList.add(list);
            }
        }


        SubCategoryAdapter cAdapter = new SubCategoryAdapter(subCategory.this, arrayList);
//        rv.setLayoutManager(new LinearLayoutManager(subCategory.this));
        rv.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
//        rv.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL));
        rv.setAdapter(cAdapter);

    }
}