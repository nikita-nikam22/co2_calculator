//This file provides the emission factor for a transport mode.


public class EmissionFactor {
    
    private final double gramsPerKm;

    public EmissionFactor(double gramsPerKm){
 
        this.gramsPerKm = gramsPerKm;
    }
    
    public double getGramsPerKm(){
        return gramsPerKm;

    }
    public static EmissionFactor getFactor(TransportMode transport){
        switch (transport)
        {
            case WALKING:
            case BIKE:
                return new EmissionFactor(0);
                
            case BUS:
                return new EmissionFactor(80);
                
            case TRAIN:
                return new EmissionFactor(40);

            case FLIGHT:
                return new EmissionFactor(250);

            case CAR:
                throw new IllegalArgumentException("Please select a specific car model -")   ;
                
                default:
                    throw new IllegalArgumentException("Unknown Transport");

        }
    }
}
