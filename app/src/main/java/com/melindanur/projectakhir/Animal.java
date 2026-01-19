package com.melindanur.projectakhir;

import android.os.Parcel;
import android.os.Parcelable;

public class Animal implements Parcelable {
    private String englishName;
    private String indonesianName;
    private String fact;
    private int imageResource;

    public Animal(String englishName, String indonesianName, String fact, int imageResource) {
        this.englishName = englishName;
        this.indonesianName = indonesianName;
        this.fact = fact;
        this.imageResource = imageResource;
    }

    protected Animal(Parcel in) {
        englishName = in.readString();
        indonesianName = in.readString();
        fact = in.readString();
        imageResource = in.readInt();
    }

    public static final Creator<Animal> CREATOR = new Creator<Animal>() {
        @Override
        public Animal createFromParcel(Parcel in) {
            return new Animal(in);
        }

        @Override
        public Animal[] newArray(int size) {
            return new Animal[size];
        }
    };

    public String getEnglishName() { return englishName; }
    public String getIndonesianName() { return indonesianName; }
    public String getFact() { return fact; }
    public int getImageResource() { return imageResource; }

    @Override
    public int describeContents() { return 0; }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(englishName);
        dest.writeString(indonesianName);
        dest.writeString(fact);
        dest.writeInt(imageResource);
    }
}