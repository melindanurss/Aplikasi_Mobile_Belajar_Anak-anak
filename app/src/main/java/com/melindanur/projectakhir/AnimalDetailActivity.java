package com.melindanur.projectakhir;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AnimalDetailActivity extends AppCompatActivity {
    private TextView textEnglish, textIndonesian, textFact;
    private ImageView imageView;
    private Button btnBack, btnSound;
    private MediaPlayer mediaPlayer;

    // Mapping nama hewan ke resource sound
    private int getSoundResource(String animalName) {
        switch(animalName.toLowerCase()) {
            case "butterfly": return R.raw.sound_butterfly;
            case "zebra": return R.raw.sound_zebra;
            case "dog": return R.raw.sound_dog;
            case "scorpion": return R.raw.sound_scorpion;
            case "giraffe": return R.raw.sound_giraffe;
            case "frog": return R.raw.sound_frog;
            case "snake": return R.raw.sound_snake;
            case "turtle": return R.raw.sound_turtle;
            case "elephant": return R.raw.sound_elephant;
            case "tiger": return R.raw.sound_tiger;
            case "cat": return R.raw.sound_cat;
            case "sheep": return R.raw.sound_sheep;
            case "lion": return R.raw.sound_lion;
            case "monkey": return R.raw.sound_monkey;
            case "ladybug": return R.raw.sound_ladybug;
            case "grasshopper": return R.raw.sound_grasshopper;
            case "rabbit": return R.raw.sound_rabbit;
            case "horse": return R.raw.sound_horse;
            default: return R.raw.sound_dog;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animal_detail);

        // Get animal data
        Animal animal = getIntent().getParcelableExtra("animal");
        if (animal == null) {
            finish();
            return;
        }

        // Initialize views
        imageView = findViewById(R.id.image_view);
        textEnglish = findViewById(R.id.text_english);
        textIndonesian = findViewById(R.id.text_indonesian);
        textFact = findViewById(R.id.text_fact);
        btnBack = findViewById(R.id.btn_back);
        btnSound = findViewById(R.id.btn_sound);

        // Set data
        imageView.setImageResource(animal.getImageResource());
        textEnglish.setText(animal.getEnglishName());
        textIndonesian.setText(animal.getIndonesianName());
        textFact.setText(animal.getFact());

        // Back button
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Sound button
        btnSound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playAnimalSound(animal.getEnglishName());
            }
        });
    }

    private void playAnimalSound(String animalName) {
        // Stop previous sound if playing
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }

        // Get sound resource
        int soundResource = getSoundResource(animalName);

        // Create and start media player
        mediaPlayer = MediaPlayer.create(this, soundResource);
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    mp.release();
                }
            });
            mediaPlayer.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}