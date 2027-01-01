package com.example.android_programs;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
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

public class Category extends AppCompatActivity {
    String nameArray[] = {"Electronics", "Books", "Clothes"};
    int imageArray[] = {R.drawable.electronics, R.drawable.books, R.drawable.clothes};
    int idArray[] = {1, 2, 3};
    RecyclerView rv;
    SQLiteDatabase db;

    ArrayList<CategoryList> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_category);
        View root = findViewById(R.id.main);
        SystemBarUtils.applySystemBarInsets(root);

        rv = findViewById(R.id.rv);

        db = openOrCreateDatabase(C._Db, MODE_PRIVATE, null);
        String categoryTable = "CREATE TABLE IF NOT EXISTS " + C._Table_Category + "(" + C._Field_CategoryId + " INTEGER PRIMARY KEY AUTOINCREMENT, " + C._Field_CategoryName + " VARCHAR(20), " + C._Field_CategoryImage + " VARCHAR(100))";
        db.execSQL(categoryTable);

        for (int i = 0; i < idArray.length; i++) {
            Cursor curChkCategory = db.query(C._Table_Category, null, C._Field_CategoryName + "=?", new String[]{nameArray[i]}, null, null, null);
            if (curChkCategory.getCount() == 0) {
                ContentValues values = new ContentValues();
                values.put(C._Field_CategoryId, idArray[i]);
                values.put(C._Field_CategoryName, nameArray[i]);
                values.put(C._Field_CategoryImage, imageArray[i]);
                long rawCount = db.insert(C._Table_Category, null, values);
                if (rawCount == -1) {
                    Toast.makeText(Category.this, "Category Insert error", Toast.LENGTH_SHORT);
                }
            }

        }

        arrayList = new ArrayList<>();

        Cursor category = db.query(C._Table_Category, null, null, null, null, null, null);
        if (category.getCount() > 0) {
            while (category.moveToNext()) {
                CategoryList list = new CategoryList();
                list.setId(category.getInt(0));
                list.setName(category.getString(1));
                list.setImage(category.getInt(2));
                arrayList.add(list);
            }
        }


//        CategoryAdapter cAdapter = new CategoryAdapter(Category.this, idArray, nameArray, imageArray);

        CategoryAdapter cAdapter = new CategoryAdapter(Category.this, arrayList);
        rv.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
//        rv.setLayoutManager(new LinearLayoutManager(Category.this));
        rv.setAdapter(cAdapter);
    }
}