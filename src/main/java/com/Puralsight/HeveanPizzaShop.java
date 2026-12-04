package com.Puralsight;

import com.Puralsight.PizzaShop.*;
import java.util.ArrayList;
import java.util.Scanner;

public class HeveanPizzaShop {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<MenuItem> orders = new ArrayList<>();

        System.out.println("=================================");
        System.out.println("     Heavenly Chains Pizza");
        System.out.println("=================================");
        System.out.println("1. Pizza - $20.99");
        System.out.println("2. Drink - $5.99");
        System.out.println("3. Garlic Knots - $9.99");
        System.out.println("4. Finish Order");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();

        MenuItem item = null;

        switch (choice) {

            case 1:

                System.out.println("\nChoose Pizza Size:");
                System.out.println("1. Small");
                System.out.println("2. Medium");
                System.out.println("3. Large");

                int sizeChoice = scanner.nextInt();
                String size;

                switch (sizeChoice) {
                    case 1:
                        size = "Small";
                        break;
                    case 2:
                        size = "Medium";
                        break;
                    case 3:
                        size = "Large";
                        break;
                    default:
                        size = "Medium";
                }

                Pizza pizza = new Pizza(size);
                pizza.displayPizza();
                orders.add(pizza);

                Cheese cheesePizza = new Cheese(size);
                cheesePizza.chooseCheese();
                cheesePizza.displayOrder();

                Meat meatPizza = new Meat(size);
                meatPizza.chooseMeat();
                meatPizza.displayOrder();

                RegularTopping toppingPizza = new RegularTopping(size);
                toppingPizza.chooseTopping();
                toppingPizza.displayOrder();

                Sauce saucePizza = new Sauce(size);
                saucePizza.chooseSauce();

                System.out.println("Selected Sauce: " +
                        saucePizza.getSauceType());

                break;

            case 2:

                item = new Drink();
                orders.add(item);

                System.out.println("You selected Drink.");
                break;

            case 3:

                item = new GarlicKnots();
                orders.add(item);

                System.out.println("You selected Garlic Knots.");
                break;

            case 4:

                System.out.println("Thank you for visiting Heavenly Pizza!");
                break;

            default:

                System.out.println("Invalid choice.");
        }

        System.out.println("\n========== YOUR ORDER ==========");

        if (orders.isEmpty()) {
            System.out.println("No items ordered.");
        } else {

            double total = 0;

            for (MenuItem order : orders) {
                System.out.println(
                        order.getName() +
                                " - $" +
                                order.getPrice()
                );

                total += order.getPrice();
            }

            System.out.println("------------------------------");
            System.out.println("Total: $" + total);
        }

        scanner.close();
    }
}