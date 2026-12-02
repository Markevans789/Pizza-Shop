package com.Puralsight.PizzaShop;

import java.util.Scanner;

public class Sauce extends Toppings {

    private String sauceType;

    public Sauce(String size) {
        super(size);
    }

    public void chooseSauce() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\nChoose your sauce:");

        System.out.println("1. Home-made Sauce");

        System.out.println("2. Jar-made");

        System.out.println("Can-made");

        System.out.println("What would you like and your wish is my commmand");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1: sauceType = "Home-made Sauce";
            break;

            case 2:
                sauceType = "Jar-made";
                break;

            case 3:
                sauceType = "Can-made";

                System.out.println("Invalid choice. Hand Tossed Sauce selected.");
        }
    }

    public String getSauceType() {
        return sauceType();
    }

    private String sauceType() {
        return "";
    }

    public void displaySauce() {

        System.out.println("Sauce: " + sauceType);
    }
}
