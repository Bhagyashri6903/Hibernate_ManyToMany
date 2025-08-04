package com.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Book {

    @Id
    private int id;
    private String title;

    @ManyToMany(mappedBy = "books")
    private List<Author> authors;

   
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<Author> getAuthors() { return authors; }
    public void setAuthors(List<Author> authors) { this.authors = authors; }
}
