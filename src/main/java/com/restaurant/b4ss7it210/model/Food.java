package com.restaurant.b4ss7it210.model;

import java.util.UUID;

public class Food
{
    private String id;
    private String name;
    private double price;
    private String category;
    private String imageUrl;

    public Food()
    {
        this.id = UUID.randomUUID().toString();
    }

    public Food(String name, double price, String category, String imageUrl)
    {
        this();
        this.name = name;
        this.price = price;
        this.category = category;
        this.imageUrl = imageUrl;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}