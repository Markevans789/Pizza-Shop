package com.Puralsight;

import com.Puralsight.PizzaShop.OrderItems;

import java.util.ArrayList;

public class Receipt extends OrderItems {

    public void printReceipt() {


        System.out.println("\n===== RECEIPT =====");

        double total = 0;

        for (MenuItem item : getItems()) {
            System.out.println(
                    item.getName() +
                            " - $" +
                            item.getPrice());

            total += item.getPrice();
        }

        System.out.println("-------------------");
        System.out.println("Total: $" + total);
        System.out.println("Thank you for choosing Heavenly Chains Pizza!");
    }

    public ArrayList<MenuItem> getItems() {
        return null;
    }
}
