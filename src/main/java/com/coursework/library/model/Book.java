package com.coursework.library.model;

public class Book extends LibraryItem {

    public Book(String itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public String getItemType() {
        return "Book";
    }
}