package com.mycompany.courseworkab;

import java.util.Scanner;

public class CourseworkAb {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int studentCount = 1;

        // Counters for grades 1 to 9
        int g1 = 0, g2 = 0, g3 = 0, g4 = 0, g5 = 0, g6 = 0, g7 = 0, g8 = 0, g9 = 0;

        while (studentCount <= 5) {

            int score;

            // SAFE input: blocks letters + invalid ranges
            while (true) {
                try {
                    System.out.print("Enter score for student " + studentCount + ": ");
                    score = scanner.nextInt();

                    if (score < 0 || score > 100) {
                        System.out.println(" Score must be between 0 and 100.");
                        continue;
                    }
                    break; // valid score
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter an integer number.");
                    scanner.next(); // clear invalid input
                }
            }

            if (score >= 80) {
                g1++;
            } else if (score >= 75) {
                g2++;
            } else if (score >= 66) {
                g3++;
            } else if (score >= 60) {
                g4++;
            } else if (score >= 50) {
                g5++;
            } else if (score >= 45) {
                g6++;
            } else if (score >= 35) {
                g7++;
            } else if (score >= 30) {
                g8++;
            } else {
                g9++;
            }

            studentCount++;
        }

        // Summary
        System.out.println("\n--- Grade Summary ---");
        System.out.println("Grade 1: " + g1);
        System.out.println("Grade 2 (D1): " + g2);
        System.out.println("Grade 3 (D2): " + g3);
        System.out.println("Grade 4 (C3): " + g4);
        System.out.println("Grade 5 (C4): " + g5);
        System.out.println("Grade 6 (C5): " + g6);
        System.out.println("Grade 7 (C6): " + g7);
        System.out.println("Grade 8 (P7): " + g8);
        System.out.println("Grade 9 (F): " + g9);

        scanner.close();
    }
}
