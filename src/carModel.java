 //Represents a car model and its WLTP emission value.

import java.util.ArrayList;
import java.util.List;

public class CarModel {

    private final String brand;
    private final String model;
    private final double WLTPemission;

    public CarModel(String brand, String model, double WLTPemission){
        this.brand =brand;
        this.model =model;
        this.WLTPemission = WLTPemission;

    }
    public String getBrand(){
        return brand;
    }
    public String getModel(){
        return model;
    }
    public double getWLTPemission(){
         return WLTPemission;
    }

    public String getFullName(){
          return brand +"  "+ model;

    }     

    public static List<CarModel>  getAllCars()
    {
      
        List<CarModel> cars = new ArrayList<>();
            cars.add(new CarModel("volkswagen", "VW Tiguan", 34));
            cars.add(new CarModel("BMW", "118d steptronic", 117));
        
            cars.add(new CarModel("jeep", "Compass mild-hybrid", 127));
            cars.add(new CarModel("Tesla", "model 3(RWD/long Range)", 0));
               
            cars.add(new CarModel("Porsche", "718 spyder RS", 288));
            cars.add(new CarModel("Mercedes-Benz", "E 220 d 9g-TRONIC", 127));

            cars.add(new CarModel("Mini ", "Countryman S ALL 4", 163));
            cars.add(new CarModel("Renault", "Clio 1. dCi 100", 108));

            cars.add(new CarModel("Ford", "Focus 2.0 TDCi", 123));
            cars.add(new CarModel("Dacia", "Sandero Stepway", 100));

            return cars;

    }


    }

    

    
    

