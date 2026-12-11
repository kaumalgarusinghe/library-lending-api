package com.iit.library.model;

public class Book extends LibraryItem {

    private static final int LOAN_PERIOD_DAYS = 21;

    private String author;

    public Book() {
    }

    public Book(Long id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public int getLoanPeriodDays() {
        return LOAN_PERIOD_DAYS;
    }

    @Override
    public String getType() {
        return "BOOK";
    }
}