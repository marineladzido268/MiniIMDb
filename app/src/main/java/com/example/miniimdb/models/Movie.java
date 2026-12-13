package com.example.miniimdb.models;

import java.util.ArrayList;
public class Movie {
    //podaci o filmu
    private String title;
    private String genre;
    private double rating;
    private String description;
    private int poster;


    //lista glumaca

    private ArrayList<Actor>actors;

    //konstruktor
    public Movie(String title, String genre, double rating, String description, int poster, ArrayList<Actor> actors) {
        this.title=title;
        this.genre = genre;
        this.rating = rating;
        this.description = description;
        this.poster = poster;
        this.actors = actors;

    }

    //dobijanje podataka

    public String getTitle(){
        return title;
    }

    public String getGenre(){
        return genre;
    }

    public double getRating() {
        return rating;
    }

    public String getDescription() {
        return description;
    }

    public int getPoster(){
        return poster;
    }

    public ArrayList<Actor> getActors() {
        return actors;
    }

    //promjena ocjene

    public void setRating (double rating) {
        this.rating = rating;
    }
}