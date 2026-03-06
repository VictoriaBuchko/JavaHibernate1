package org.example.hibernate.bookProject.model;
import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;
    protected String title;
    protected String author;
    protected int year;
    protected String genre;
    protected int pages;

    @Column(length = 2000)
    protected String description;

    public Book() {
        this.title = "Невідома назва";
        this.author = "Невідомий автор";
        this.year = 2000;
        this.genre = "Невідомий жанр";
        this.pages = 0;
        this.description = "";
    }

    public Book(String title, String author, int year,
                String genre, int pages, String description) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.genre = genre;
        this.pages = pages;
        this.description = description;
    }

    public Book(int id, String title, String author, int year,
                String genre, int pages, String description) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.genre = genre;
        this.pages = pages;
        this.description = description;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}