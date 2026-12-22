
/*
Q9. Smart Thermostat Seasonal Energy Mode Selector
Filename: SmartThermostat.java
Question
Create a Java program that selects an air-conditioning mode based on the season and current room temperature.
- Summer (S):
  - Above 28°C: High Cool
  - 23°C to 28°C: Eco Cool
  - Below 23°C: Fan Only
- Winter (W):
  - Below 16°C: High Heat
  - 16°C to 22°C: Eco Heat
  - Above 22°C: Fan Only
For the given input, determine the active mode and recommended target temperature.
 */


import java.util.*;

public class SmartThermostatCalculator {

    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Name of the Season for Winter Press : 'W' and for Summer Press : 'S'" );

        char season = sc.next().charAt(0);

        System.out.println("Enter the Temperature in Celsius : " );
        double temperature = sc.nextDouble();


        String res = ((season == 'S' || season == 's' ) && (temperature > 28)) ? "High Cool" :
                     ((season == 'S' || season == 's' ) && (temperature <= 28 || temperature>=23)) ? "Eco Cool" :
                     ((season == 'S' || season == 's' ) && (temperature <23)) ? "Fan Only" :
                     ((season == 'W' || season == 'w' ) && (temperature < 16)) ? "High Heat" :
                     ((season == 'W' || season == 'w' ) && (temperature >= 16 || temperature <= 22)) ? "Eco Heat" : "Fan Only";



                     System.out.println("Season: "+season+" | Temp: "+ temperature+" C -> Mode: "+ res);


    }
    
}
