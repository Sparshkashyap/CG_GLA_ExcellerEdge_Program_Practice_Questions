/*

Parcel Delivery Priority Lane Score Assigner
Filename: ParcelPriorityCalculator.java
Question
Create a Java program to calculate a parcel's priority score based on its delivery conditions.

Priority points:
- Fragile: +40
- Perishable: +50
- Express: +30
- Distance above 200 km: +20
Priority categories:
- Score 80 or above: Tier-1 Urgent.
- Score 40 to 79: Tier-2 Fast.
- Score below 40: Tier-3 Standard.

*/



import java.util.Scanner;

public class ParcelPriorityCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Is Parcel Fragile (true/false): ");
        boolean fragile = sc.nextBoolean();

        System.out.print("Is Parcel Perishable (true/false): ");
        boolean perishable = sc.nextBoolean();

        System.out.print("Is Delivery Express (true/false): ");
        boolean express = sc.nextBoolean();

        System.out.print("Enter Distance in KM: ");
        int distance = sc.nextInt();

        int score = 0;

        if (fragile) {
            score += 40;
        }

        if (perishable) {
            score += 50;
        }

        if (express) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score
                + " | Tier: " + tier);

        sc.close();
    }
}
