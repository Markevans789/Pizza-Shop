package com.Puralsight.PizzaShop;

import com.Puralsight.MenuItem;

import java.util.ArrayList;

public class OrderItems{

    protected ArrayList<MenuItem> items = new ArrayList<>();
    protected String itemName;

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }

    public void OrderItem(String itemName) {
        this.itemName = itemName;
    }
}

