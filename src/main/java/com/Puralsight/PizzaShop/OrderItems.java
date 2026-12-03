package com.Puralsight.PizzaShop;

public class OrderItems {
    protected String itemName;

    public void OrderItem(String itemName) {
        this.itemName = itemName;
    }

    public void displayItem() {
        System.out.println(itemName);
    }
}
