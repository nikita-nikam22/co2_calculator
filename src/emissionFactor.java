//This file provides the emission factor for a transport mode.


public class emissionFactor {
    
    private final double gramsPerKm;

    public emissionFactor(double gramsPerKm){
 
        this.gramsPerKm = gramsPerKm;
    }
    
    public double getGramsPerKm(){
        return gramsPerKm;

    }
    public static emissionFactor getFactor(transportMode transport){
        switch (transport)
        {
            case WALKING:
                return new emissionFactor(0);

            case BIKE:
                return new emissionFactor(0);
                
            case BUS:
                return new emissionFactor(80);
                
            case TRAIN:
                return new emissionFactor(40);    

            case FLIGHT:
                return new emissionFactor(250);    

            case CAR:
                throw new IllegalArgumentException("Please select a specific car model -")   ;
                
                default:
                    throw new IllegalArgumentException("Unknown Transport");

        }
    }
}
