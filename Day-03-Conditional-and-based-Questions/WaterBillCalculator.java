/*

Water Supply Meter Tiered Commercial Bill
Filename: WaterBillCalculator.java
Question
Create a Java program to calculate a commercial water bill using progressive usage slabs.
- First 20 kL: ₹15 per kL.
- Next 30 kL: ₹28 per kL.
- Above 50 kL: ₹42 per kL.
- Usage below 15 kL gets ₹100 rebate.
- Usage above 60 kL gets a 12% levy on the usage charge.

*/





import java.util.Scanner;

public class WaterBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Water Usage in kL: ");
        double usage = sc.nextDouble();

        double charge = 0;
        double rebate = 0;
        double levy = 0;

        if (usage <= 20) {
            charge = usage * 15;
        } else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        } else {
            charge = (20 * 15) + (30 * 28)
                    + (usage - 50) * 42;
        }

        if (usage < 15) {
            rebate = 100;
        }

        if (usage > 60) {
            levy = charge * 12 / 100;
        }

        double total = charge - rebate + levy;

        System.out.printf("Usage Charge: Rs %.2f", charge);
        System.out.printf(" | Levy (12%%): Rs %.2f", levy);
        System.out.printf(" | Total: Rs %.2f%n", total);

        sc.close();
    }
}
