package com.example.planetapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class MyCustomAdapter extends ArrayAdapter<Planet> {

    private ArrayList<Planet> planetArrayList;
    Context context;

    public MyCustomAdapter(ArrayList<Planet> planetArrayList, Context context) {
        super(context, R.layout.item_list_layout, planetArrayList);
        this.planetArrayList = planetArrayList;
        this.context = context;
    }

    private static class MyViewHolder {
        TextView planetName;
        TextView moonCount;
        ImageView planetImage;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Planet planets = getItem(position);

        MyViewHolder myviewHolder;
        final View result;

        if(convertView == null){
            myviewHolder = new MyViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.item_list_layout, parent, false);

            myviewHolder.planetName = (TextView) convertView.findViewById(R.id.textView);
            myviewHolder.moonCount = (TextView) convertView.findViewById(R.id.moonCountText);
            myviewHolder.planetImage = (ImageView) convertView.findViewById(R.id.imageView);

            result = convertView;

            convertView.setTag(myviewHolder);
        }else{
            myviewHolder = (MyViewHolder) convertView.getTag();
            result = convertView;
        }

        myviewHolder.planetName.setText(planets.getPlanetName());
        myviewHolder.moonCount.setText(planets.getMoonCount());
        myviewHolder.planetImage.setImageResource(planets.getPlanetImage());

        return result;

    }
}
