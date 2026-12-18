/*

4. Clock Angle Between Hour and Minute Hands
Question

Write a Java program to calculate the smaller angle between the hour hand and minute hand of an analog clock for a given time.

The minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour and 0.5 degrees per minute.

Calculate the smaller angle between the two hands at 3:30.

Solution

First, I will calculate the position of both clock hands.
- The hour hand position is calculated using (hour % 12) * 30 + minute * 0.5.
- The minute hand position is calculated using minute * 6.
Then I will find the absolute difference between both positions.

If the difference is greater than 180 degrees, I will subtract it from 360 to get the smaller angle.

Finally, I will print the result.

*/


public class ClockAngleCalculator {
    public static void main(String[] args) {

        int hour = 3;
        int minute = 30;

        // Calculating hour hand position
        double hourAngle = (hour % 12) * 30
                           + minute * 0.5;

        // Calculating minute hand position
        double minuteAngle = minute * 6;

        // Finding the difference
        double angle = Math.abs(hourAngle - minuteAngle);

        // Finding the smaller angle
        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf(
            "Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
            hour, minute, angle
        );
    }
}
