/*
2. Freight Cargo Multi-Zone Distance and Hazard Tariff
Question

Write a Java program to calculate freight charges based on the destination zone and shipment weight. Different zones have different per-kg rates.

If the shipment weight is more than 50 kg, add a 10% heavy-load fee. If the cargo is hazardous, add ₹500 as a safety escort fee. If priority overnight service is selected, multiply the final combined charge by 1.25.

Calculate the total charge for a 60 kg hazardous shipment going to Zone E with priority service.

Solution

First, I will select the rate according to the destination zone. Then I will multiply the rate by the shipment weight to get the base charge.

After that:
- If weight is more than 50 kg, I will add 10% of the base charge.
- If the shipment is hazardous, I will add ₹500.
- If priority service is selected, I will multiply the combined amount by 1.25.
Finally, I will display all charges separately. */





public class FreightCalculator {
    public static void main(String[] args) {

        char zone = 'E';
        double weight = 60;
        boolean hazardous = true;
        boolean priority = true;

        double rate = 0;

        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone");
                return;
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}
