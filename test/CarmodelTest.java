// Tests the car-list size, fields, and validity of emission values.

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class CarmodelTest {
    
     @Test
    public void testCarListContainsTenModels() {

        List<CarModel> cars = CarModel.getAllCars();

        assertEquals(10, cars.size());
    }

    @Test
    public void testCarBrand() {

        List<CarModel> cars = CarModel.getAllCars();

        assertEquals("volkswagen", cars.get(0).getBrand());
    }

    @Test
    public void testCarModelName() {

        List<CarModel> cars = CarModel.getAllCars();

        assertEquals("VW Tiguan", cars.get(0).getModel());
    }

    @Test
    public void testCarEmissionValue() {

        List<CarModel> cars = CarModel.getAllCars();

        assertEquals(34, cars.get(0).getWLTPemission());
    }

    @Test
    public void testFullCarName() {

        List<CarModel> cars = CarModel.getAllCars();

        assertEquals("volkswagen  VW Tiguan",
                cars.get(0).getFullName());
    }

    @Test
    public void testAllCarsHaveValidEmissionValues() {

        List<CarModel> cars = CarModel.getAllCars();

        for (CarModel car : cars) {
            assertTrue(car.getWLTPemission() >= 0);
        }
    }
}

