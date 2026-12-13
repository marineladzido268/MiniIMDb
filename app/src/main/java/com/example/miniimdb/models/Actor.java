package com.example.miniimdb.models;

public class Actor {

    //podaci o glumcu

    private String name;
    private int image;

    //konstruktor

    public Actor (String name, int image){
        this.name=name;
        this.image=image;
    }

    //dobijanje imena glumca

    public String getName(){
        return name;
    }
    //slike glumca
    public int getImage(){
        return image;
    }
}
