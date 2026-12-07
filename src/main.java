import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class main {
       public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        double UniversityTotal =0.0;
        double HomeCountryTotal= 0.0;

        List<travelEntry> journeys =new ArrayList<>();
        boolean addAnotherJourney =true;
       
        while (addAnotherJourney) {     
        
        System.out.println("------------------------------------------");
        System.out.println("Nikitas co2 Calculator");
        System.out.println("------------------------------------------");

        System.out.println("1.university Travel");
        System.out.println("2.Home-country Travel");
        System.out.println("Enter your choice:");


        int PurposeChoice = scanner.nextInt();

        travelPurpose selectedPurpose;
        if(PurposeChoice ==1)
        {
            selectedPurpose=travelPurpose.University;

        }else if (PurposeChoice ==2){
            selectedPurpose =travelPurpose.Home_country;
        }else {
            System.out.println("Invalid Choice.");
              continue;
        }

        System.out.println(" How many transportation segment do you use?");
        int numberOfsegment =scanner.nextInt();

        if(numberOfsegment <=0) {
            System.out.println("Please enter at least one segment.");
            continue;
        }
    
        for (int i=0; i<numberOfsegment; i++)
        {
        System.out.println("------------------------------------------");
        System.out.println( "Select transportation" );
        System.out.println("------------------------------------------");

        System.out.println( "1. walking" );
        System.out.println( "2. bike" );
        System.out.println( "3. Car" );
        System.out.println( "4. Bus" );
        System.out.println( "5. Train");
        System.out.println( "6.Flight");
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

            case 6: 
                selectedTransport =transportMode.FLIGHT;
               break;

            default:

            System.out.println( "Invalid choice. Please select again");
            i--;
            continue;
            
        }

        double factor;
        if (selectedTransport  == transportMode.CAR){
            List<carModel> cars =carModel.getAllCars();
            
            System.out.println("-------------------------------------------");
            System.out.println("\n Available Car Models: ");
            System.out.println("-------------------------------------------");

            for (int j=0; j<cars.size();j++){
                System.out.println((j+1) + "  " + cars.get(j).getFullName() );

            }
            System.out.println("\n Select car Number:");
            int carChoice =scanner.nextInt();
            if(carChoice < 1 || carChoice> cars.size()){
            System.out.println("\n Invalid car selection. Please try again.");
            i--;
            continue;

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
    
    if (distance <=0){
        System.out.println("Invalid Distance. Please enter a positive value");
        i--;
        continue;
    }
     System.out.println("-------------------------------------------");
    System.out.println("Enter travel frequency:");
    int frequency = scanner.nextInt();

    if(frequency <=0)
    {
        System.out.println("Invalid Frequency. Please enter a positive number");
        i--;
        continue;
    }

    //double result = co2EmissionCalc.calculateCo2(distance, frequency, factor);

    travelEntry entry= new travelEntry(selectedPurpose, selectedTransport, distance, frequency, factor);

    double result  = entry.getTotalEmission();

    journeys.add(entry);
    if (selectedPurpose == travelPurpose.University){
        UniversityTotal +=result;
    }else {
        HomeCountryTotal += result;
    
    }

    System.out.println("------------------------------------------");
    System.out.println("Calculation Result: ");
    System.out.println("------------------------------------------");
    System.out.println("Purpose: "+selectedPurpose);
    System.out.println("Transport:   " +selectedTransport);
    System.out.println("Distance:    " +distance+ "km");
    System.out.println("Frequency:   " + frequency);
    System.out.println("Emission factor:    " +factor+ "g/km");
    System.out.println("total Co2 emission  " +result + "kg");
} 

System.out.print("\n do you want to add another journey? (yes/no):");
String ans= scanner.next();

if (ans.equalsIgnoreCase("no")){
    addAnotherJourney = false;
}else if (!ans.equalsIgnoreCase("yes"))
{
    System.out.println("Answer not recognised");
    addAnotherJourney = false;
}
}

    System.out.println("------------------------------------------");
    System.out.println("Final Report");

    System.out.println("------------------------------------------");

    System.out.printf("University travel total : %.3f kg Co2%n",UniversityTotal);
    System.out.printf("Home country travel total : %.3f kg Co2%n", HomeCountryTotal);

    System.out.printf("Combined Total : %.3f kg Co2%n", UniversityTotal+ HomeCountryTotal);
    System.out.println("Number of recorded segment:" +journeys.size());
    System.out.println("------------------------------------------");

    scanner.close();
    }
}
