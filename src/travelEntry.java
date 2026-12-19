//This file Stores one travel segment and its calculated CO2 emissions.

import app.co2EmissionCalc;
public class travelEntry {
    
    private travelPurpose purpose;
    private transportMode transport;
    private double distance;
    private int frequency;
    private double emissionFactor;
    private double totalemission;

public travelEntry(
    travelPurpose purpose, transportMode transport, double distance, int frequency,double emissionFactor){
        this.purpose =purpose;
        this.transport = transport;
        this.distance = distance;
        this.frequency = frequency;
        this.emissionFactor = emissionFactor;
         this.totalemission = co2EmissionCalc.calculateCo2(distance, frequency, emissionFactor);

    }

    public travelPurpose getPurpose(){
        return purpose;

    }

    public transportMode getTransportMode()
    {
        return transport;

    }

    public double getDistance()
    {
        return distance;

    }

    public int getFrequency(){
        return frequency;

    }
    public double getEmissionFactor(){
        return emissionFactor;
    }

    public double getTotalEmission()
    {
        return totalemission;
    }
}
