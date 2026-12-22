/*
Train Arrival 24-Hour Time Addition With Day Wrap
Filename: TrainArrivalCalculator.java
Question
Create a Java program that calculates the arrival time of a train using its departure time and journey duration.
- Accept departure hour and minute.
- Accept journey duration in minutes.
- Calculate total minutes.
- Find how many days later the train arrives.
- Display the final arrival time in HH:MM format.
*/


import java.util.Scanner;

public class TrainArrivalCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Departure Hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter Departure Minute: ");
        int minute = sc.nextInt();

        System.out.print("Enter Travel Duration (minutes): ");
        int duration = sc.nextInt();

        int totalMinutes = (hour * 60) + minute + duration;

        int days = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                arrivalHour, arrivalMinute, days);

        sc.close();
    }
}
