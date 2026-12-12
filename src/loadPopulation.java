
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
public class loadPopulation {
	
	public static void main(String[] args) {
		//initialize scanner and choice for switch-case
        Scanner scanner = new Scanner(System.in);
        int choice;
        //traps everything in a do-while as long user doesnt press 0
        do {
        	
     //interactes with user so they pick what file to load
	 System.out.println("Press 1 to view the population in a county using the FIPS");
	 System.out.println("Press 2 to view the population in a county using the county name, state");
	 System.out.println("Press 3 to view  the population in a total state using the state postal abbreviations");
	 System.out.println("Press 4 to change the population in a county using the FIPS");
	 System.out.println("Press 5 to change the population in a county using the county name, state");
	 System.out.println("Press 0 to exit");
	 
	 choice = scanner.nextInt();
	//user pressed one, lets user look up population through county Fips
     switch (choice) {
         case 1:
        	 List<countyCoords> coordList = null;
        	 
        	 try {
                 coordList = countyCoords.readCountyCoordsTXT("countyCoords.txt");
                 
                 Scanner scanFips = new Scanner(System.in);
                 
                 System.out.print("Enter a FIPS code to view population (or type exit to quit) ");
                 System.out.println("");
                 String userInput = scanFips.nextLine();

                 while (!userInput.equalsIgnoreCase("exit")) {
                     boolean found = false;
                     for (countyCoords coord : coordList) {
                         if (coord.fips.equals(userInput)) {
                             System.out.println("Population in County with FIPS " + userInput + " is " + coord.population);
                             found = true;
                             break;
                         }
                     }
                     if (!found) {
                         System.out.println("County with FIPS " + userInput + " not found.");
                     }

                     System.out.print("Enter another FIPS code (or type exit to quit) ");
                     userInput = scanFips.nextLine();
                 }

                 System.out.println("Program 1 exited");
             
             } catch (FileNotFoundException ex) {
                 ex.printStackTrace();
                 return; // Exit the program 
             }
             break;
           //user pressed two, looks up population using state and county name
         case 2:
        	
        	    List<countyCoords> county = null;
        	    List<countyFips> countyFipsList = null;
        	    List<stateFips> postalList = null;

        	    try {
        	        county = countyCoords.readCountyCoordsTXT("countyCoords.txt");
        	        countyFipsList = countyFips.readCountyFips("countyFips.csv");
        	        postalList = stateFips.readPostalCode("stateFips.csv");

        	        Scanner scanCountyState = new Scanner(System.in);
        	        
        	        System.out.print("View the population in a county using the county name, state ");
        	        System.out.println("");
        	        System.out.println("Do you want to view a county's population? (type yes or type exit to close program) ");
        	        String userInput = scanCountyState.nextLine();

        	        stateFips.crossRef(county, countyFipsList, postalList);

        	        while (!userInput.equalsIgnoreCase("exit") && userInput.equalsIgnoreCase("yes")) {
        	            Scanner scanCounty = new Scanner(System.in);

        	            System.out.print("Enter a state ");
        	            String userState = scanCountyState.nextLine();

        	            System.out.print("Enter a county ");
        	            String userCounty = scanCounty.nextLine();

        	            boolean found = false;
        	            for (countyCoords coord : county) {
        	                if (userState.equals(coord.getState()) && userCounty.equals(coord.getCountyName())) {
        	                    System.out.println("Population in " + userCounty + "and " + userState + " is " + coord.getPopulation());
        	                    found = true;
        	                    break;
        	                }
        	            }

        	            if (!found) {
        	                System.out.println("County " + userCounty + " and State "+userState+ " not found.");
        	            }

        	            System.out.print("Do you want to another county's population? (type yes or type exit to close program) ");
        	            userInput = scanCountyState.nextLine();
        	        }

        	        System.out.println("Program 2 closed");

        	    } catch (FileNotFoundException ex) {
        	        ex.printStackTrace();
        	        return; // Exit the program 
        	    }

        	    break;
        	  //user pressed three, looks up population using state abbre
         case 3:
        	    List<countyCoords> postCoord = null;
        	    List<countyFips> postCounty = null;
        	    List<stateFips> postpostalList = null;

        	    try {
        	        postCoord = countyCoords.readCountyCoordsTXT("countyCoords.txt");
        	        postCounty = countyFips.readCountyFips("countyFips.csv");
        	        postalList = stateFips.readPostalCode("stateFips.csv");

        	        Scanner scanPostAbre = new Scanner(System.in);
        	        System.out.print("View the population in a total state using the state postal abbreviations ");
        	        System.out.println("");
        	        System.out.println("Do you want to view a state's total population? (type yes or type exit to close program) ");
        	        String userInput = scanPostAbre.nextLine();


        	        stateFips.crossRef(postCoord, postCounty, postpostalList);


        	        while (!userInput.equalsIgnoreCase("exit") && userInput.equalsIgnoreCase("yes")) {
        	            Scanner scanPost = new Scanner(System.in);
        	            System.out.print("Enter a postal abbreviation ");
        	            String postalCode = scanPost.nextLine();

        	            boolean found = false;
        	            int totalPopulation = 0;

        	            for (countyCoords coord : postCoord) {
        	                if (postalCode.equals(coord.getPostal())) {
        	                        totalPopulation += Integer.parseInt(coord.getPopulation());
        	                        System.out.println("Total Population in postal abbreviation " + postalCode + " is " + totalPopulation);
        	                        found = true;
        	                        break;
        	                    }
        	            }

        	            if (!found) {
        	                System.out.println("Postal abbreviation " + postalCode + " is not found.");
        	            }

        	            System.out.print("Do you want to view another state's total population? (type yes or type exit to close program) ");
        	            userInput = scanPostAbre.nextLine();
        	        }

        	        System.out.println("Program 3 exited");
        	    } catch (FileNotFoundException ex) {
        	        ex.printStackTrace();
        	        return; // Exit the program 
        	    }
        	    break;
        	  //user pressed four, changes population of fips
         case 4:
        	    List<countyCoords> changeCoord = null;
        	    List<countyFips> changeCounty = null;
        	    List<stateFips> changePostList = null;

        	    try {
        	        String filePath = "countyCoords.txt";
        	        changeCoord = countyCoords.readCountyCoordsTXT(filePath);

        	        Scanner changeScan = new Scanner(System.in);

        	        System.out.println("Do you want to update a population? (type yes or type no to close program) ");
        	        String updateResponse = changeScan.nextLine(); // Change to changeScan

        	        while (updateResponse.equalsIgnoreCase("yes")) {
        	            System.out.print("Enter a Fips code to update population ");
        	            String fipsInput = changeScan.nextLine();  // Change to changeScan

        	            boolean found = false;
        	            for (countyCoords coord : changeCoord) {
        	                if (coord.getFips().equals(fipsInput)) {
        	                    System.out.print("Enter the new population for Fips " + fipsInput + ": ");
        	                    String newPopulation = changeScan.nextLine();  // Change to changeScan
        	                    coord.setPopulation(newPopulation);
        	                    found = true;
        	                    System.out.println("Population updated. FIPS " + fipsInput + " now has a population of " + newPopulation);
        	                    break;
        	                }
        	            }
        	            if (!found) {
        	                System.out.println("County with Fips " + fipsInput + " not found.");
        	            }

        	            System.out.println("Do you want to update another population? (type yes or type no to close program)");
        	            updateResponse = changeScan.nextLine();  // Change to changeScan
        	        }

        	        // Write the updated changeCoord back to the file
        	        countyCoords.writeCoordsToFile(filePath, changeCoord);
        	        System.out.println("All updates have been saved to " + filePath);

        	    } catch (FileNotFoundException e) {
        	        e.printStackTrace();
        	    }

        	    break;
        	  //user pressed five, changes population of county in a state
         case 5:
        	    List<countyCoords> changeCoord2 = null;
        	    List<countyFips> changeCounty2 = null;
        	    List<stateFips> changepostalList = null;

        	    try {
        	        String filePath = "countyCoords.txt";
        	        changeCoord2 = countyCoords.readCountyCoordsTXT(filePath);
        	        changeCounty2 = countyFips.readCountyFips("countyFips.csv");
        	        stateFips.crossRef(changeCoord2, changeCounty2, changepostalList);

        	        Scanner changeScanner = new Scanner(System.in);
        	        System.out.println("Do you want to update a population? (type yes or type no to close program) ");
        	        String updateResponse = changeScanner.nextLine();

        	        while (updateResponse.equalsIgnoreCase("yes")) {
        	            System.out.print("Enter the target state: ");
        	            String userChangeState = changeScanner.nextLine();

        	            System.out.print("Enter the target county: ");
        	            String userChangeCounty = changeScanner.nextLine();

        	            boolean found = false;
        	            for (countyCoords coord : changeCoord2) {
        	                if (userChangeState.equals(coord.getState()) && userChangeCounty.equals(coord.getCountyName())) {
        	                    System.out.print("Enter the new population for " + userChangeCounty + ", " + userChangeState + ": ");
        	                    String newPopulation = changeScanner.nextLine();
        	                    coord.setPopulation(newPopulation);
        	                    found = true;
        	                    System.out.println("Population updated. " + userChangeCounty + ", " + userChangeState + " now has a population of " + newPopulation);
        	                    break;
        	                }
        	            }
        	            if (!found) {
        	                System.out.println("County or State " + userChangeCounty + ", " + userChangeState + " not found.");
        	            }

        	            System.out.println("Do you want to update another population? (type yes or type no to close program) ");
        	            updateResponse = changeScanner.nextLine();
        	        }

        	        // Write the updated changeCoord2 back to the file
        	        countyCoords.writeCoordsToFile(filePath, changeCoord2);
        	        System.out.println("All updates have been saved to " + filePath);


        	    } catch (FileNotFoundException e) {
        	        e.printStackTrace();
        	    }

        	    break;
        	  //user pressed zero, exits program
         case 0:
             System.out.println("goodbye");
             break;
             
             //user didn't put a valid number
         default:
             System.out.println("Please choose something valid.");
     }

 } while (choice != 0);

 scanner.close();
	
	 
	}	 
}
