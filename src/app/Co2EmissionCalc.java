 //Calculates total CO2 emissions for a travel segment.

package app;

import static org.mockito.ArgumentMatchers.anyChar;

public class Co2EmissionCalc {

    public static double calculateCo2(
        double distance,
        int frequency,
        double emissionfactor )
    {
        double totaldistance = distance * frequency;
        double totalemission = totaldistance * emissionfactor;

        return totalemission / 1000;

    }
}