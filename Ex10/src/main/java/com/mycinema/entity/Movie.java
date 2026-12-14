package com.mycinema.entity;

import java.sql.Timestamp;

public class Movie {

    private int id;
    private String movieCode;
    private Integer categoryId;
    private String title;
    private String director;
    private Timestamp dateReleased;

    public Movie() {
    }

    public Movie(int id, String movieCode, Integer categoryId, String title,
                 String director, Timestamp dateReleased) {
        this.id = id;
        this.movieCode = movieCode;
        this.categoryId = categoryId;
        this.title = title;
        this.director = director;
        this.dateReleased = dateReleased;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMovieCode() {
        return movieCode;
    }

    public void setMovieCode(String movieCode) {
        this.movieCode = movieCode;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Timestamp getDateReleased() {
        return dateReleased;
    }

    public void setDateReleased(Timestamp dateReleased) {
        this.dateReleased = dateReleased;
    }
}
