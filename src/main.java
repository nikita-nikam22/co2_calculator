import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
       
        
        System.out.println("------------------------------------------");
        System.out.println( "Select transportation" );
        System.out.println("------------------------------------------");

        System.out.println( "1. walking" );
        System.out.println( "2. bike" );
        System.out.println( "3. Car" );
        System.out.println( "4. Bus" );
        System.out.println( "5. Train");
    
        System.out.println("\n Enter Your choice: ");
        int ch = scanner.nextInt();

        transportMode selectedTransport;
         
        switch (ch) {
            case 1:
                selectedTransport = transportMode.WALKING;
                break;
            
            case 2:
                selectedTransport = transportMode.BIKE;
                break;
                
            case 3:
                selectedTransport = transportMode.CAR ;
                break;

            case 4:
                selectedTransport = transportMode.BUS;
                break;

            case 5:
                selectedTransport = transportMode.TRAIN; 
                break; 

            default:

            System.out.println( "Invalid choice");
            scanner.close();
            return;
            
        }

        double factor;
        if (selectedTransport  == transportMode.CAR){
            List<carModel> cars =carModel.getAllCars();
            
            System.out.println("-------------------------------------------");
            System.out.println("\n Available Car Models: ");
            System.out.println("-------------------------------------------");

            for (int i=0; i<cars.size();i++){
                System.out.println((i+1) + "  " + cars.get(i).getFullName() );

            }
            System.out.println("\n Select car Number:");
            int carChoice =scanner.nextInt();
            if(carChoice < 1 || carChoice> cars.size()){
            System.out.println("\n Invalid car selection.");
            scanner.close();
            return;

        }
        carModel selectedCar = cars.get(carChoice -1);
        factor = selectedCar.getWLTPemission();
        System.out.println("Selected car:" +selectedCar.getFullName());
    }else
    {
        emissionFactor selectedFactor = emissionFactor.getFactor(selectedTransport);
        factor = selectedFactor.getGramsPerKm();

    }
     System.out.println("-------------------------------------------");
    System.out.println("Enter Distance in km:");
    double distance =scanner.nextDouble();
     System.out.println("-------------------------------------------");
    System.out.println("Enter travel frequency:");
    int frequency = scanner.nextInt();
    double result = co2EmissionCalc.calculateCo2(distance, frequency, factor);

    System.out.println("------------------------------------------");
    System.out.println("Calculation Result: ");
    System.out.println("------------------------------------------");

    System.out.println("Transport:   " +selectedTransport);
    System.out.println("Distance:    " +distance + "km");
    System.out.println("Frequency:   " + frequency);
    System.out.println("Emisson factor:      " +factor+ "g/km");
    System.out.println("total Co2 emisssion  " +result + "kg");
   
    scanner.close();
    }
}
