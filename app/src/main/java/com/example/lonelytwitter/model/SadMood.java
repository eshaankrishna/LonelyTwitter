package com.example.lonelytwitter.model;

import java.util.Date;

public class SadMood extends Mood {

    // Default constructor
    public SadMood() {
        super();
    }

    // Constructor with date
    public SadMood(Date date) {
        super(date);
    }

    @Override
    public String getMoodType() {
        return "Sad";
    }
}
