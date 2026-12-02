package com.Puralsight.PizzaShop;

import java.util.Scanner;

public class RegularTopping extends Toppings {
    private String toppings;
    private String topping;

    public RegularTopping(String size) {
        super(size);
    }

    public void chooseTopping() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\nChoose a regular topping:");
        System.out.println("1. Mushrooms");
        System.out.println("2. Onions");
        System.out.println("3. Green Peppers");
        System.out.println("4. Black Olives");

        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                String topping = "Mushrooms";
                break;
            case 2:
                topping = "Onions";
                break;
            case 3:
                topping = "Green Peppers";
                break;
            case 4:
                topping = "Black Olives";
                break;
            default:
                topping = "Mushrooms";
                System.out.println("Invalid choice. Mushrooms selected.");
        }
    }

    public String getTopping() {
        String topping = "";
        return topping;
    }

    public void displayOrder() {
        System.out.println("\n--- Pizza Order ---");
        displayPizza();
        System.out.println("Regular Topping: " + topping);
    }
}
