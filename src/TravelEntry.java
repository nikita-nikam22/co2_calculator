//This file Stores one travel segment and its calculated CO2 emissions.

import app.Co2EmissionCalc;
public class TravelEntry {
    
    private TravelPurpose purpose;
    private TransportMode transport;
    private double distance;
    private int frequency;
    private double emissionFactor;
    private double totalemission;

public TravelEntry(
    TravelPurpose purpose, TransportMode transport, double distance, int frequency,double emissionFactor){
        this.purpose =purpose;
        this.transport = transport;
        this.distance = distance;
        this.frequency = frequency;
        this.emissionFactor = emissionFactor;
         this.totalemission = Co2EmissionCalc.calculateCo2(distance, frequency, emissionFactor);

    }

    public TravelPurpose getPurpose(){
        return purpose;

    }

    public TransportMode getTransportMode()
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
