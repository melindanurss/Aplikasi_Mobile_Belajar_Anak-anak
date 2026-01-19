package com.melindanur.projectakhir;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class AnimalAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Animal> animalList;

    public AnimalAdapter(Context context, ArrayList<Animal> animalList) {
        this.context = context;
        this.animalList = animalList != null ? animalList : new ArrayList<>();
    }

    @Override
    public int getCount() {
        return animalList.size();
    }

    @Override
    public Object getItem(int position) {
        return animalList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_animal, parent, false);
            holder = new ViewHolder();
            holder.imageView = convertView.findViewById(R.id.image_view);
            holder.textEnglish = convertView.findViewById(R.id.text_english);
            holder.textIndonesian = convertView.findViewById(R.id.text_indonesian);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Animal animal = animalList.get(position);

        // Set gambar hewan
        holder.imageView.setImageResource(animal.getImageResource());

        // Hilangkan background color atau beri rounded corners
        holder.imageView.setBackgroundResource(R.drawable.circle_background_blue);

        holder.textEnglish.setText(animal.getEnglishName());
        holder.textIndonesian.setText(animal.getIndonesianName());

        return convertView;
    }

    static class ViewHolder {
        ImageView imageView;
        TextView textEnglish;
        TextView textIndonesian;
    }
}