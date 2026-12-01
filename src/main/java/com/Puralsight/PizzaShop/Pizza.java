package com.Puralsight.PizzaShop;

import com.Puralsight.MenuItem;

public class Pizza extends MenuItem {

    private String size;

    public Pizza(String size) {

        super("Pizza", 20.99);
        this.size = "";
        // default size
    }


    public Pizza(String name, String size) {
        super("Pizza", 20.99);
        this.size = size;
    }

    public Pizza() {
    }

    public void displayPizza() {
        System.out.println("Pizza: " + getName());
        System.out.println("Size: " + size);
        System.out.println("Price: $" + getPrice());
    }
}

