package com.example.lonelytwitter.model;

import java.util.Date;

public class HappyMood extends Mood {

    // Default constructor
    public HappyMood() {
        super();
    }

    // Constructor with date
    public HappyMood(Date date) {
        super(date);
    }

    @Override
    public String getMoodType() {
        return "Happy";
    }
}
