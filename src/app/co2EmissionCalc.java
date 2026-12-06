package app;
public class co2EmissionCalc {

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
