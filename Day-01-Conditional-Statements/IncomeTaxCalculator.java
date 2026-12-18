/*
1. Annual Personal Income Tax Progressive Slab Calculator
Question

Write a Java program to calculate annual income tax using four progressive tax slabs. The first ₹3,00,000 is tax-free, the next ₹4,00,000 is taxed at 5%, the next ₹5,00,000 is taxed at 10%, and income above ₹12,00,000 is taxed at 15%.

After calculating the base tax, add 4% health and education cess. Finally, calculate the total tax and net take-home income.

Solution

First, I will take the annual taxable income. Then I will calculate the tax according to each slab.
- Income up to ₹3,00,000 has no tax.
- Income between ₹3,00,000 and ₹7,00,000 is taxed at 5%.
- Income between ₹7,00,000 and ₹12,00,000 is taxed at 10%.
- Income above ₹12,00,000 is taxed at 15%.
After calculating the base tax, I will calculate 4% cess and add it to the base tax. Finally, I will subtract the total tax from the annual income.*/


public class IncomeTaxCalculator {
    public static void main(String[] args) {

        double income = 1400000.00;
        double baseTax = 0;

        if (income > 1200000) {
            baseTax = (400000 * 0.05)
                    + (500000 * 0.10)
                    + ((income - 1200000) * 0.15);
        } else if (income > 700000) {
            baseTax = (400000 * 0.05)
                    + ((income - 700000) * 0.10);
        } else if (income > 300000) {
            baseTax = (income - 300000) * 0.05;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double takeHome = income - totalTax;

        System.out.printf("Base Tax       : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cess);
        System.out.printf("Total Tax      : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home  : Rs %.2f%n", takeHome);
    }
}
