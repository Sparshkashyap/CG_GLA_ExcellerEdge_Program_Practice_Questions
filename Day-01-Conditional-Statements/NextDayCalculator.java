
/*
3. Calendar Next-Day Date Rollover Calculator
Question

Write a Java program to calculate the next day's date from a given day, month, and year. The program should handle months having 30 and 31 days, leap years in February, and year changes after December 31.

For example, if the current date is 28-02-2024, the next date should be 29-02-2024 because 2024 is a leap year.

Solution

First, I will check how many days are in the given month.

For February, I will check whether the year is a leap year or not. If it is a leap year, February has 29 days; otherwise, it has 28 days.

Then I will increase the day by one. If the day becomes greater than the number of days in that month, I will set the day to 1 and increase the month by one.

If the month becomes greater than 12, I will set it to 1 and increase the year by one. */








public class NextDayCalculator {
    public static void main(String[] args) {

        int day = 28;
        int month = 2;
        int year = 2024;

        int daysInMonth = 0;

        // Checking the number of days in the month
        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                daysInMonth = 31;
                break;

            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;

            case 2:
                if ((year % 400 == 0) ||
                    (year % 4 == 0 && year % 100 != 0)) {
                    daysInMonth = 29;
                } else {
                    daysInMonth = 28;
                }
                break;

            default:
                System.out.println("Invalid Month");
                return;
        }

        // Moving to the next day
        day++;

        if (day > daysInMonth) {
            day = 1;
            month++;
        }

        // Checking year change
        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n",
                           day, month, year);
    }
}

