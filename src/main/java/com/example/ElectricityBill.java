package com.example;

public class ElectricityBill {

    public static int calculateBill(int units) {
        if (units <= 100) return units * 1;
        else if (units <= 200) return (100 * 1) + (units - 100) * 2;
        else return (100 * 1) + (100 * 2) + (units - 200) * 3;
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please provide units as argument");
            return;
        }

        int units = Integer.parseInt(args[0]);
        int bill = calculateBill(units);

        System.out.println("Units: " + units);
        System.out.println("Total Bill: ₹" + bill);
    }
}
