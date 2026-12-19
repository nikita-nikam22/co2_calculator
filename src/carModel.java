 //Represents a car model and its WLTP emission value.

import java.util.ArrayList;
import java.util.List;

public class carModel {

    private final String brand;
    private final String model;
    private final double WLTPemission;

    public carModel(String brand, String model, double WLTPemission){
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

    public static List<carModel>  getAllCars()
    {
      
        List<carModel> cars = new ArrayList<>();
            cars.add(new carModel("volkswagen", "VW Tiguan", 34));
            cars.add(new carModel("BMW", "118d steptronic", 117));
        
            cars.add(new carModel("jeep", "Compass mild-hybrid", 127));
            cars.add(new carModel("Tesla", "model 3(RWD/long Range)", 0));
               
            cars.add(new carModel("Porsche", "718 spyder RS", 288));
            cars.add(new carModel("Mercedes-Benz", "E 220 d 9g-TRONIC", 127));

            cars.add(new carModel("Mini ", "Countryman S ALL 4", 163));
            cars.add(new carModel("Renault", "Clio 1. dCi 100", 108));

            cars.add(new carModel("Ford", "Focus 2.0 TDCi", 123));
            cars.add(new carModel("Dacia", "Sandero Stepway", 100));

            return cars;

    }


    }

    

    
    

