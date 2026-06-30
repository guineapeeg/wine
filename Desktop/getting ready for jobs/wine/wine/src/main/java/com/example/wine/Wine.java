package com.wine.demo;

public class Wine{
    
    public String country;
    public String type;
    public String name;
    public double litres_per_container;
    public int containers;
    public double alcohol;
    public double price;

    public Wine(String c, String t, String n, double l, int c, double a, double p){

        this.country = c;
        this.type = t;
        this.name = n;
        this.litres_per_container = l;
        this.containers = c;
        this.alcohol = a;
        this.price = p;

    }



}