package com.coursework.library.model;

public class Journal extends LibraryItem {

    // Attributes
    private String publisher;
    private int issueNumber;

    // Constructor
    public Journal(String itemId, String title, String author,
                   String publisher, int issueNumber) {

        super(itemId, title, author);
        this.publisher = publisher;
        this.issueNumber = issueNumber;
    }

    // Getter for publisher
    public String getPublisher() {
        return publisher;
    }

    // Setter for publisher
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    // Getter for issue number
    public int getIssueNumber() {
        return issueNumber;
    }

    // Setter for issue number
    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    // Override getItemType()
    @Override
    public String getItemType() {
        return "Journal";
    }
}