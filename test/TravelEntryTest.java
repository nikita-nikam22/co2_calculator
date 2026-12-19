
// Tests that travel data is stored correctly and its emissions are calculated.
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TravelEntryTest {

    @Test
    public void testUniversityTravelEntry() {

        TravelEntry entry = new TravelEntry(
                TravelPurpose.University,
                TransportMode.BUS,
                100,
                2,
                80
        );

        assertEquals(TravelPurpose.University, entry.getPurpose());
        assertEquals(TransportMode.BUS, entry.getTransportMode());
        assertEquals(100, entry.getDistance());
        assertEquals(2, entry.getFrequency());
        assertEquals(80, entry.getEmissionFactor());
        assertEquals(16.0, entry.getTotalEmission(), 0.001);
    }

    @Test
    public void testHomeCountryTravelEntry() {

        TravelEntry entry = new TravelEntry(
                TravelPurpose.Home_country,
                TransportMode.FLIGHT,
                200,
                1,
                250
        );

        assertEquals(TravelPurpose.Home_country, entry.getPurpose());
        assertEquals(TransportMode.FLIGHT, entry.getTransportMode());
        assertEquals(200, entry.getDistance());
        assertEquals(1, entry.getFrequency());
        assertEquals(250, entry.getEmissionFactor());
        assertEquals(50.0, entry.getTotalEmission(), 0.001);
    }

    @Test
    public void testZeroEmissionTravelEntry() {

        TravelEntry entry = new TravelEntry(
                TravelPurpose.University,
                TransportMode.BIKE,
                10,
                5,
                0
        );

        assertEquals(0.0, entry.getTotalEmission(), 0.001);
    }

    @Test
    public void testTravelEntryGetters() {

        TravelEntry entry = new TravelEntry(
                TravelPurpose.Home_country,
                TransportMode.TRAIN,
                150,
                2,
                40
        );

        assertEquals(TravelPurpose.Home_country, entry.getPurpose());
        assertEquals(TransportMode.TRAIN, entry.getTransportMode());
        assertEquals(150, entry.getDistance());
        assertEquals(2, entry.getFrequency());
        assertEquals(40, entry.getEmissionFactor());
        assertEquals(12.0, entry.getTotalEmission(), 0.001);
    }
}
