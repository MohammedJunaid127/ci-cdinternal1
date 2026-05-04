package com.example;

import java.util.Scanner;

public class ElectricityBill {

    public static int calculateBill(int units) {
        int bill = 0;

        if (units <= 100) {
            bill = units * 1;
        } else if (units <= 200) {
            bill = (100 * 1) + (units - 100) * 2;
        } else {
            bill = (100 * 1) + (100 * 2) + (units - 200) * 3;
        }

        return bill;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter units consumed: ");
        int units = scanner.nextInt();

        int totalBill = calculateBill(units);

        System.out.println("Total Electricity Bill: ₹" + totalBill);

        scanner.close();
    }
}
