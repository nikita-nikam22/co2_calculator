// Tests that every transport mode receives the expected emission factor.

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class EmissionfactorTest {
    
    @Test 
    public void WalkingEmission(){
        emissionFactor factor = emissionFactor.getFactor(transportMode.WALKING);
        assertEquals(0, factor.getGramsPerKm());
        }

            
    @Test 
    public void BusEmission(){
        emissionFactor factor = emissionFactor.getFactor(transportMode.BUS);
        assertEquals(80, factor.getGramsPerKm());
        }

    @Test 
    public void BikeEmission(){
        emissionFactor factor = emissionFactor.getFactor(transportMode.BIKE);
        assertEquals(0, factor.getGramsPerKm());
        }

        
    @Test 
    public void TrainEmission(){
        emissionFactor factor = emissionFactor.getFactor(transportMode.TRAIN);
        assertEquals(40, factor.getGramsPerKm());
        }

        
    @Test 
    public void FlightEmission(){
        emissionFactor factor = emissionFactor.getFactor(transportMode.FLIGHT);
        assertEquals(250, factor.getGramsPerKm());
        }

        
  @Test
    public void CarRequiresSpecificModel() {
    assertThrows(
        IllegalArgumentException.class,
        () -> emissionFactor.getFactor(transportMode.CAR)
    );
}

}