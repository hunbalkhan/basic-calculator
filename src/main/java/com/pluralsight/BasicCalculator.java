package com.pluralsight;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        scanner.nextLine();

        // Giving selecting options for user.
        System.out.println("Possible calculations:");
        System.out.println("(A)dd)");
        System.out.println("(S)ubtract)");
        System.out.println("(M)ultiply)");
        System.out.println("(D)ivide)");
        System.out.println("Please select an option: ");
        String choice = scanner.nextLine();

        // Calculations with IF statements.
        if (choice.equalsIgnoreCase("A")) {
            System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        }
        else if (choice.equalsIgnoreCase("S")) {
            System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
        }
        else if (choice.equalsIgnoreCase("M")) {
            System.out.println(num1 + " x " + num2 + " = " + (num1 * num2));
        }
        else if (choice.equalsIgnoreCase("D")) {
            System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
        }
        else {
            System.out.println("Invalid option selected.");
        }

    }

}
