package com.example.android_programs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SubCategoryAdapter extends RecyclerView.Adapter<SubCategoryAdapter.ViewHolder> {
//    int[] subcategoryIdArray;
//    int[] categoryIdArray;
//    String[] subcategoryNameArray;
//    int[] subcategoryImageArray;
    Context context;
    ArrayList<subCategoryList>arrayList;
//    public SubCategoryAdapter(Context context,int []subcategoryIdArray,int []categoryIdArray,String[]subcategoryNameArray,int []subcategoryImageArray){
//        this.context=context;
//        this.subcategoryIdArray=subcategoryIdArray;
//        this.categoryIdArray=categoryIdArray;
//        this.subcategoryNameArray=subcategoryNameArray;
//        this.subcategoryImageArray=subcategoryImageArray;
//    }
    public SubCategoryAdapter(Context context, ArrayList<subCategoryList>arrayList){
        this.context=context;
        this.arrayList=arrayList;
    }

    @NonNull
    @Override
    public SubCategoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView= LayoutInflater.from(context).inflate(R.layout.item_category,parent,false);
        return new ViewHolder(itemView);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView txtTitle;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            img=itemView.findViewById(R.id.imgIcon);
            txtTitle=itemView.findViewById(R.id.txtTitle);
        }
    }
    @Override
    public void onBindViewHolder(@NonNull SubCategoryAdapter.ViewHolder holder, int position) {
        holder.img.setImageResource(arrayList.get(position).getImage());
        holder.txtTitle.setText(arrayList.get(position).getName());
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

}
