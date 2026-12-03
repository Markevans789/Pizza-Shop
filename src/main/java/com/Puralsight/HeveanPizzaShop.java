package com.Puralsight;

import com.Puralsight.PizzaShop.*;

import com.Puralsight.MenuItem;

import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.ArrayList;

public class HeveanPizzaShop {

    public static <OrderItem extends MenuItem> void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<OrderItem> orders = new ArrayList<>();

        System.out.println(" Heavenly chains Pizza ");

        System.out.println(" Pizza  $20.99");

        System.out.println(" Drink $5.99");

        System.out.println(" Garlic Knots $9.99");

        System.out.println(" No thank you");

        System.out.print("Welcome to Heavenly pizza what would like today? ");

        System.out.println("Please pick One, Two, or Three Thank you");

            int choice = scanner.nextInt();

            MenuItem item = null;

            switch (choice) {
                case 1:
                    String size = "";
                    item = new Pizza(size);
                    System.out.println("You selected Pizza.");

                    ((Pizza) item).displayPizza();
                    System.out.println("Choose a size:");
                    System.out.println("1. Small");
                    System.out.println("2. Medium");
                    System.out.println("3. Large");

                    System.out.println("Pizza Size: " + size);

                    int sizeChoice = scanner.nextInt();
                    size = "";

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
                    Cheese cheesePizza = null;

                    cheesePizza = new Cheese(size);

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

                    System.out.println("Selected Sauce: " + saucePizza.getSauceType());
                    break;
                case 2:
                    item = new Drink();
                    System.out.println("You selected Drink");
                    break;
                case 3:
                    item = new GarlicKnots();
                    System.out.println("You selected Garlic Knots.");
                    break;
                case 4:
                    System.out.println("No thank you");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
            if (item != null) {
                System.out.println("You selected "
                        + item.getName()
                        + " for $"
                        + item.getPrice());
            }

        System.out.println("\n===== YOUR ORDER =====");

        if (orders.isEmpty()) {
            System.out.println("No items ordered.");
        } else {
            for (MenuItem order : orders) {
                System.out.println(
                        order.getName() +
                                " - $" +
                                order.getPrice()
                );
            }
        }

        scanner.close();

        }

    }
