package com.example.android_programs;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder>{
    Context context;
    ArrayList<ProductsList> arrayList;

    public ProductAdapter(Context context, ArrayList<ProductsList> arrayList) {
        this.context=context;
        this.arrayList=arrayList;
    }

    @NonNull
    @Override
    public ProductAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView=LayoutInflater.from(context).inflate(R.layout.item_product,parent,false);
        return new ViewHolder(itemView);
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        ImageView img;
        TextView name,orignalPrice,discountPrice,discription;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            img=itemView.findViewById(R.id.imgIcon);
            name=itemView.findViewById(R.id.txtName);
            orignalPrice=itemView.findViewById(R.id.txtOrignalPrice);
            discountPrice=itemView.findViewById(R.id.txtDiscountPrice);
            discription=itemView.findViewById(R.id.txtDescription);
        }
    }
    @Override
    public void onBindViewHolder(@NonNull ProductAdapter.ViewHolder holder, int position) {
        holder.img.setImageResource(Integer.parseInt(arrayList.get(position).getImage()));
        holder.name.setText(arrayList.get(position).getName());
        holder.orignalPrice.setText(Integer.toString(arrayList.get(position).getOriginalPrice()));
        holder.discountPrice.setText(Integer.toString(arrayList.get(position).getDiscountPrice()));
        holder.discription.setText(arrayList.get(position).getDescription());
        holder.itemView.setOnClickListener(v->{
            AppConstants C=new AppConstants();
            SharedPreferences.Editor spEd= context.getSharedPreferences(C._SharedPref_File,Context.MODE_PRIVATE).edit();
            spEd.putInt(C._Field_ProductId,arrayList.get(position).getProductId());
            spEd.putString(C._Field_ProductName,arrayList.get(position).getName());
            spEd.putString(C._Field_ProductImage,arrayList.get(position).getImage());
            spEd.putString(C._Field_ProductDescription,arrayList.get(position).getDescription());
            spEd.putInt(C._Field_ProductOrignalPrice,arrayList.get(position).getOriginalPrice());
            spEd.putInt(C._Field_ProductDiscountPrice,arrayList.get(position).getDiscountPrice());
            spEd.apply();
            Intent i=new Intent(context, ProductDetail.class);
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

}