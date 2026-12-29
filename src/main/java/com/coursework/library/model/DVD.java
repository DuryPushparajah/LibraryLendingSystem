package com.coursework.library.model;

public class DVD extends LibraryItem {

    private int durationMinutes;

    public DVD(String itemId, String title, String author,
               int durationMinutes) {

        super(itemId, title, author);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getItemType() {
        return "DVD";
    }
}
