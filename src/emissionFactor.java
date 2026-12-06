
public class emissionFactor {
    private final transportMode transport;
    private final double gramsPerKm;

    public emissionFactor(transportMode transport, double gramsPerKm){
        this.transport = transport;
        this.gramsPerKm = gramsPerKm;
    }
    
    public transportMode getTransport(){
        return transport;
    }
    public double getGramsPerKm(){
        return gramsPerKm;

    }
    public static emissionFactor getFactor(transportMode transport){
        switch (transport)
        {
            case WALKING:
                return new emissionFactor(transport,0);

            case BIKE:
                return new emissionFactor(transport,0);
                
            case BUS:
                return new emissionFactor(transport,80);
                
            case TRAIN:
                return new emissionFactor(transport,40);    

            case FLIGHT:
                return new emissionFactor(transport, 250);    

            case CAR:
                throw new IllegalArgumentException("Please select a specific car model -")   ;
                
                default:
                    throw new IllegalArgumentException("Unknown Transport");

        }
    }
}
