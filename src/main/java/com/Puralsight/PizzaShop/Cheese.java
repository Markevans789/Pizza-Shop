package com.Puralsight.PizzaShop;

import java.util.Scanner;

public class Cheese  extends Toppings {

    private String cheeseType;

    public Cheese(String size) {
        super(size);
    }

    public void chooseCheese(){
        Scanner scanner = new Scanner (System.in);

        System.out.println("\nChoose your cheese:");

        System.out.println("1. Mozzarella");
        System.out.println("2. Cheddar");
        System.out.println("3. Provolone");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                cheeseType = "Mozzarella";
                break;
            case 2:
                cheeseType = "Cheddar";
                break;
            case 4:
                cheeseType = "Provolone";
                break;
            default:
                cheeseType = "Mozzarella";
        }

        System.out.println("Invalid choice. Mozzarella selected.");
    }
    public void displayOrder() {
        System.out.println("\n--- Pizza Order ---");
        String size = "";
        System.out.println("Size: " + size);
        System.out.println("Cheese: " + cheeseType);
    }
}

