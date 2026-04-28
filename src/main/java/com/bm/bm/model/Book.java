package com.bm.bm.model;

import jakarta.validation.constraints.*;

public class Book {
    private int id;

    @NotBlank(message = "Không được để trống")
    @Size(min = 5, max = 150, message = "Từ 5 - 150 ký tự")
    private String title;

    @NotBlank(message = "Không được để trống")
    @Size(min = 2, max = 100, message = "Từ 2 - 100 ký tự")
    private String author;

    @NotBlank(message = "Không được để trống")
    @Pattern(regexp = "\\d{13}", message = "ISBN phải đúng 13 chữ số")
    private String isbn;

    @NotNull(message = "Không được để trống")
    @Min(value = 1900, message = ">= 1900")
    @Max(value = 2026, message = "<= năm hiện tại")
    private int publicationYear;

    @NotNull(message = "Không được để trống")
    @Min(value = 1000, message = ">= 1000")
    @Max(value = 1000000, message = "<= 1.000.000")
    private double price;

    public Book(int id, String title, String author, String isbn, int publicationYear, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.price = price;
    }

    public Book() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
