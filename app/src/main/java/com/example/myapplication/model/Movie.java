package com.example.myapplication.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

public class Movie implements Serializable {
    private int id;
    @SerializedName("name")
    private String title;
    
    @SerializedName("premiered")
    private String premieredDate;
    
    private Rating rating;
    private Image image;
    
    @SerializedName("summary")
    private String description;

    public static class Rating implements Serializable {
        private Double average;
        public Double getAverage() { return average; }
    }

    public static class Image implements Serializable {
        private String medium;
        private String original;
        public String getMedium() { return medium; }
        public String getOriginal() { return original; }
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    
    public int getYear() {
        if (premieredDate != null && premieredDate.length() >= 4) {
            try {
                return Integer.parseInt(premieredDate.substring(0, 4));
            } catch (Exception e) {
                return 0;
            }
        }
        return 0;
    }

    public double getRating() {
        return (rating != null && rating.getAverage() != null) ? rating.getAverage() : 0.0;
    }

    public String getPoster() {
        return (image != null) ? image.getMedium() : "";
    }
    
    public String getLargePoster() {
        return (image != null) ? image.getOriginal() : "";
    }

    public String getDescription() { return description; }
}
