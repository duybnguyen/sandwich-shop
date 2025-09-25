package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Regular: base price $5.45");
        System.out.println("2. Large: base price $8.95");
        System.out.print("What option would you like (1 or 2): ");
        int sandwichSize = scanner.nextInt();

        System.out.print("How old are you: ");
        int age = scanner.nextInt();

        double basePrice = sandwichSize == 1 ? 5.45 : 8.95;
        double totalPrice = age < 18 ? basePrice * .9 : basePrice * .8;

        System.out.printf("Total price is $%f", totalPrice);


    }
}
