
// Tests that travel data is stored correctly and its emissions are calculated.
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TravelEntryTest {

    @Test
    public void testUniversityTravelEntry() {

        travelEntry entry = new travelEntry(
                travelPurpose.University,
                transportMode.BUS,
                100,
                2,
                80
        );

        assertEquals(travelPurpose.University, entry.getPurpose());
        assertEquals(transportMode.BUS, entry.getTransportMode());
        assertEquals(100, entry.getDistance());
        assertEquals(2, entry.getFrequency());
        assertEquals(80, entry.getEmissionFactor());
        assertEquals(16.0, entry.getTotalEmission(), 0.001);
    }

    @Test
    public void testHomeCountryTravelEntry() {

        travelEntry entry = new travelEntry(
                travelPurpose.Home_country,
                transportMode.FLIGHT,
                200,
                1,
                250
        );

        assertEquals(travelPurpose.Home_country, entry.getPurpose());
        assertEquals(transportMode.FLIGHT, entry.getTransportMode());
        assertEquals(200, entry.getDistance());
        assertEquals(1, entry.getFrequency());
        assertEquals(250, entry.getEmissionFactor());
        assertEquals(50.0, entry.getTotalEmission(), 0.001);
    }

    @Test
    public void testZeroEmissionTravelEntry() {

        travelEntry entry = new travelEntry(
                travelPurpose.University,
                transportMode.BIKE,
                10,
                5,
                0
        );

        assertEquals(0.0, entry.getTotalEmission(), 0.001);
    }

    @Test
    public void testTravelEntryGetters() {

        travelEntry entry = new travelEntry(
                travelPurpose.Home_country,
                transportMode.TRAIN,
                150,
                2,
                40
        );

        assertEquals(travelPurpose.Home_country, entry.getPurpose());
        assertEquals(transportMode.TRAIN, entry.getTransportMode());
        assertEquals(150, entry.getDistance());
        assertEquals(2, entry.getFrequency());
        assertEquals(40, entry.getEmissionFactor());
        assertEquals(12.0, entry.getTotalEmission(), 0.001);
    }
}
