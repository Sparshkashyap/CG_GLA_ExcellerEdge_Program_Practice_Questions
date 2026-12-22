/*

Exact Change Coin & Note Minimum Breakdown
Filename: ChangeCalculator.java
Question
Create a Java program that calculates the change returned to a customer after purchasing a ticket.

Use Indian denominations:

₹500, ₹200, ₹100, ₹50, ₹20, ₹10, ₹5, ₹2 and ₹1.

The program should calculate the minimum number of notes and coins using the largest denominations first.

*/


import java.util.Scanner;

public class ChangeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Paid Amount: ");
        int paid = sc.nextInt();

        System.out.print("Enter Ticket Fare: ");
        int fare = sc.nextInt();

        if (paid < fare) {
            System.out.println("Insufficient Amount");
            sc.close();
            return;
        }

        int change = paid - fare;

        System.out.println("Change Owed: Rs " + change);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int note : notes) {
            int count = change / note;

            if (count > 0) {
                System.out.print(note + "x" + count + " | ");
            }

            change = change % note;
        }

        sc.close();
    }
}
