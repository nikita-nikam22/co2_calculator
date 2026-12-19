// Tests that every transport mode receives the expected emission factor.

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class EmissionfactorTest {
    
    @Test 
    public void WalkingEmission(){
        EmissionFactor factor = EmissionFactor.getFactor(TransportMode.WALKING);
        assertEquals(0, factor.getGramsPerKm());
        }

            
    @Test 
    public void BusEmission(){
        EmissionFactor factor = EmissionFactor.getFactor(TransportMode.BUS);
        assertEquals(80, factor.getGramsPerKm());
        }

    @Test 
    public void BikeEmission(){
        EmissionFactor factor = EmissionFactor.getFactor(TransportMode.BIKE);
        assertEquals(0, factor.getGramsPerKm());
        }

        
    @Test 
    public void TrainEmission(){
        EmissionFactor factor = EmissionFactor.getFactor(TransportMode.TRAIN);
        assertEquals(40, factor.getGramsPerKm());
        }

        
    @Test 
    public void FlightEmission(){
        EmissionFactor factor = EmissionFactor.getFactor(TransportMode.FLIGHT);
        assertEquals(250, factor.getGramsPerKm());
        }

        
  @Test
    public void CarRequiresSpecificModel() {
    assertThrows(
        IllegalArgumentException.class,
        () -> EmissionFactor.getFactor(TransportMode.CAR)
    );
}

}