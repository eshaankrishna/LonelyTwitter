package com.example.lonelytwitter.model;

import java.util.Date;

public abstract class Mood {

    // Attribute (private = encapsulation)
    private Date date;

    // Constructor 1: default date
    public Mood() {
        this.date = new Date();
    }

    // Constructor 2: date passed as argument
    public Mood(Date date) {
        this.date = date;
    }

    // Getter
    public Date getDate() {
        return date;
    }

    // Setter
    public void setDate(Date date) {
        this.date = date;
    }

    // Abstract method
    public abstract String getMoodType();
}
