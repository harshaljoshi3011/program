 package test;

import java.util.Scanner;

public class ElectricityBill {

    public static double calculateBill(double units) {
        double bill = 0;

        if (units <= 100) {
            bill = units * 5.5;
        } else if (units <= 200) {
            
            bill = 550 + (units * 6.5); 
        } else if (units <= 300) {
            bill = 1200 + ((units - 200) * 7.5);
        } else {
            bill = 1950 + ((units - 300) * 8.5);
        }

        return bill + 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the electricity units consumed:");
        double units = sc.nextDouble();

        double totalBill = calculateBill(units);
        System.out.println("Total Electricity Bill is: Rs " + totalBill);
    }
}