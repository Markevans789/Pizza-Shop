package com.Puralsight;

public class MenuItem {
    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public MenuItem(String name) {
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    

}
