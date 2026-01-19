package com.melindanur.projectakhir;

import android.content.Context;
import java.util.ArrayList;

public class AnimalData {
    public static ArrayList<Animal> getAnimalList(Context context) {
        ArrayList<Animal> animals = new ArrayList<>();

        String[] englishNames = context.getResources().getStringArray(R.array.animal_names);
        String[] indonesianNames = context.getResources().getStringArray(R.array.animal_names_id);
        String[] facts = getAnimalFacts();

        // Tambahkan array resource gambar
        int[] imageResources = {
                R.drawable.animal_butterfly,
                R.drawable.animal_zebra,
                R.drawable.animal_dog,
                R.drawable.animal_scorpion,
                R.drawable.animal_giraffe,
                R.drawable.animal_frog,
                R.drawable.animal_snake,
                R.drawable.animal_turtle,
                R.drawable.animal_elephant,
                R.drawable.animal_tiger,
                R.drawable.animal_cat,
                R.drawable.animal_sheep,
                R.drawable.animal_lion,
                R.drawable.animal_monkey,
                R.drawable.animal_ladybug,
                R.drawable.animal_grasshopper,
                R.drawable.animal_rabbit,
                R.drawable.animal_horse
        };

        for (int i = 0; i < englishNames.length; i++) {
            animals.add(new Animal(
                    englishNames[i],
                    indonesianNames[i],
                    facts[i],
                    imageResources[i] // Gunakan resource gambar
            ));
        }

        return animals;
    }

    private static String[] getAnimalFacts() {
        return new String[] {
                "Butterflies taste with their feet!",
                "Each zebra has a unique pattern of stripes.",
                "Dogs can understand up to 250 words.",
                "Scorpions glow under ultraviolet light.",
                "Giraffes only need 5-30 minutes of sleep.",
                "Frogs absorb water through their skin.",
                "Snakes smell with their tongue.",
                "Turtles have been on Earth for over 200 million years.",
                "Elephants can recognize themselves in mirrors.",
                "No two tigers have the same stripes.",
                "Cats sleep for about 70% of their lives.",
                "Sheep have excellent memory.",
                "Lion's roar can be heard up to 8km.",
                "Monkeys use tools to help them eat.",
                "Ladybugs can eat up to 5,000 insects in their lifetime.",
                "Grasshoppers have ears on their bellies.",
                "Rabbits can jump up to 90 cm in the air.",
                "Horses can sleep both lying down and standing up."
        };
    }
}