// Tests the formula, unit conversion, decimal values, and zero inputs.

import app.co2EmissionCalc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Co2EmissionTest {

    @Test
    public void NormalCalculation() {
        double result = co2EmissionCalc.calculateCo2(100, 2, 80);
        assertEquals(16.0, result, 0.001);
    }

    @Test 
    public void SmallDistance(){
        double result = co2EmissionCalc.calculateCo2(10, 1, 100);
        assertEquals(1.0,result,0.001);
    }

     @Test 
    public void LargeDistance(){
        double result = co2EmissionCalc.calculateCo2(1000, 2, 120);
        assertEquals(240.0,result,0.001);
    }
    @Test
    public void ZeroEmission() {
        double result = co2EmissionCalc.calculateCo2(100, 2, 0);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    public void ZeroDistance() {
        double result = co2EmissionCalc.calculateCo2(0, 5, 80);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    public void ZeroFrequency() {
        double result = co2EmissionCalc.calculateCo2(100, 0, 80);
        assertEquals(0.0, result, 0.001);
    }

     @Test 
    public void DecimalDistance(){
        double result = co2EmissionCalc.calculateCo2(12.5, 2, 80);
        assertEquals(2.0,result,0.001);
    }

    
     @Test 
    public void DecimalEmissionFactor(){
        double result = co2EmissionCalc.calculateCo2(100, 2, 12.5);
        assertEquals(2.5,result,0.001);
    }
}