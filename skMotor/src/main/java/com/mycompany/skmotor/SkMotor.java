

package com.mycompany.skmotor;

import java.util.Scanner;

public class SkMotor {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the registration number your: ");
        String regNumber = scanner.next();

        double price;
        while (true) {
            try {
                System.out.println("Enter the price that car: ");
                price = scanner.nextDouble();
                break;
            } catch (Exception e) {
                System.out.println(" Invalid input! Please enter a number.");
                scanner.next(); // clear wrong input
            }
        }

        double expenses;
        while (true) {
            try {
                System.out.print("Enter the expenses: ");
                expenses = scanner.nextDouble();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
            }
        }

        double balanceLeft;
        while (true) {
            try {
                System.out.println("Enter the balanceLeft: ");
                balanceLeft = scanner.nextDouble();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
            }
        }

        double[] bidders = new double[3];
        int index = 0;

        for (int i = 0; i < 3; i++) {
            while (true) {
                try {
                    System.out.println("please bidder number " + (i + 1) + " enter your price:");
                    bidders[i] = scanner.nextDouble();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.next();
                }
            }
        }

        System.out.println(bidders[0] + "|" + bidders[1] + "|" + bidders[2]);

        double firstValue = Math.max(bidders[0], bidders[1]);
        double finalValue = Math.max(firstValue, bidders[2]);

        for (int i = 0; i < 3; i++) {
            if (bidders[i] == finalValue) {
                index = i;
            }
        }
        System.out.println("the bidder " + (index + 1) +
                " won with an amount of : " + finalValue + "$ !!!!");

        System.out.println("regNumb:" + regNumber +
                " | price:" + price +
                " | balanceleft: " + balanceLeft);
        double profitOrLoss = finalValue - (price + expenses + balanceLeft);

        if (profitOrLoss > 0) {
            System.out.print("the Profit is: " + profitOrLoss);
        } else if (profitOrLoss < 0) {
            System.out.print("the Loss is: " + profitOrLoss);
        } else {
            System.out.print("Not a bad deal, no profit no loss !!!!");
        }

        scanner.close();
    }
}
