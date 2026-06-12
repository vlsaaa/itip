package com.etip72.model;

import java.time.LocalDate;

public class Book {

    private String title;
    private String author;
    private int pages;
    private LocalDate publishedAt;

    public Book() {
    }

    public Book(String title, String author, int pages, LocalDate publishedAt) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.publishedAt = publishedAt;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public LocalDate getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(LocalDate publishedAt) {
        this.publishedAt = publishedAt;
    }
}
