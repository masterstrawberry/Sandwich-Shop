package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double sandwich = 0.0;
        double total_cost = 0.0;
        boolean loaded = false;

        System.out.println("Choose size of sandwich(1 or 2):");
        System.out.println("1: Regular $5.45");
        System.out.println("2: Large $8.95");

        int option = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Would you like the sandwich loaded?(yes/no): ");
        String user_loaded = scanner.nextLine().toLowerCase();


        System.out.println("Enter your age:");
        int age = scanner.nextInt();

        if (option == 1) {
            sandwich = 5.45;
            if (user_loaded.equals("yes")){
                sandwich += 1.0;
            }
        }else{
            sandwich = 8.95;
            if (user_loaded.equals("yes")){
                sandwich += 1.75;
            }
        }


        if (age <= 17) {
            total_cost = sandwich * .9;
            System.out.println("Total amount: " + total_cost );
        }else{
            total_cost = sandwich * .8;
            System.out.println("Total amount: " + total_cost );
        }

    }
}