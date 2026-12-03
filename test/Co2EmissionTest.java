package test;
import app.co2EmissionCalc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Co2EmissionTest {

    @Test
    public void testNormalCalculation() {
        double result = co2EmissionCalc.calculateCo2(100, 2, 80);
        assertEquals(16.0, result, 0.001);
    }

    @Test
    public void testWalking() {
        double result = co2EmissionCalc.calculateCo2(100, 2, 0);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    public void testBicycle() {
        double result = co2EmissionCalc.calculateCo2(50, 4, 0);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    public void testZeroDistance() {
        double result = co2EmissionCalc.calculateCo2(0, 5, 80);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    public void testZeroFrequency() {
        double result = co2EmissionCalc.calculateCo2(100, 0, 80);
        assertEquals(0.0, result, 0.001);
    }
}