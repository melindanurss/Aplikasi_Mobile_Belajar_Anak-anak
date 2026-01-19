package com.melindanur.projectakhir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AnimalListActivity extends AppCompatActivity {
    private GridView gridView;
    private AnimalAdapter adapter;
    private ArrayList<Animal> animalList;
    private TextView textEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animal_list);

        // Back button
        Button btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Initialize views
        gridView = findViewById(R.id.grid_view);
        textEmpty = findViewById(R.id.text_empty);

        // Load animal data
        animalList = AnimalData.getAnimalList(this);

        // Check if data is empty
        if (animalList.isEmpty()) {
            textEmpty.setVisibility(View.VISIBLE);
            gridView.setVisibility(View.GONE);
        } else {
            textEmpty.setVisibility(View.GONE);
            gridView.setVisibility(View.VISIBLE);

            // Setup adapter
            adapter = new AnimalAdapter(this, animalList);
            gridView.setAdapter(adapter);

            // Item click listener
            gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    Animal selectedAnimal = animalList.get(position);
                    Intent intent = new Intent(AnimalListActivity.this, AnimalDetailActivity.class);
                    intent.putExtra("animal", selectedAnimal);
                    startActivity(intent);
                }
            });
        }
    }
}