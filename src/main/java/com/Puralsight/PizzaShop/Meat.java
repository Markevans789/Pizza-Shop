package com.Puralsight.PizzaShop;

import java.util.Scanner;

public class Meat extends Toppings {
    private String meatType;

    public Meat(String size)
    {
        super(size);
    }

    public void chooseMeat() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\\nChoose your meat:");

        System.out.println("1. Pepperoni");
        System.out.println("2. Sausage");
        System.out.println("3. Bacon");
        System.out.println("4. Ham");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                meatType = "Pepperoni";
                break;
            case 2:
                meatType = "Sausage";
                break;
            case 3:
                meatType = "Bacon";
                break;
            case 4:
                meatType = "Ham";
                break;
            default:
                meatType = "Pepperoni";
                System.out.println("Invalid choice. Pepperoni selected.");
        }
    }

    public String getMeatType() {
        return meatType;
    }

    public void displayOrder() {
        System.out.println("\n--- Pizza Order ---");
        displayPizza();
        System.out.println("Meat: " + meatType);
    }
}
