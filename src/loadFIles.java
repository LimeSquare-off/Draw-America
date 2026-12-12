import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;




public class loadFIles {
	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        //traps everything in a do-while as long user doesnt press 0
        do {
	//interactes with user so they pick what file to load
	 System.out.println("Press 1 to load countyCoords.txt");
	 System.out.println("Press 2 to load countyFips.csv");
	 System.out.println("Press 3 to load stateFips.csv");
	 System.out.println("Press 0 to exit");
	 //scans number user puts in
	 choice = scanner.nextInt();

     switch (choice) {
     //user pressed one, reads and loads countyCoords txt 
         case 1:
             List<countyCoords> coordList = null;
        	 
        	 try {
                 coordList = countyCoords.readCountyCoordsTXT("countyCoords.txt");
               
             } catch (FileNotFoundException ex) {
                 ex.printStackTrace();
                 return; // Exit the program 
             }
        	 for (countyCoords coord : coordList) {
                 System.out.println("Fips: " + coord.fips);
                 System.out.println("Population: " + coord.population);
                 System.out.println("Coordinates: " + coord.coordinates);
                 System.out.println();
             }
             break;
             //user pressed two, reads and loads countyFips csv 
         case 2:
             List<countyFips> countyFipsList = null;
             
             try {
                
                 countyFipsList = countyFips.readCountyFips("countyFips.csv");
             } catch (FileNotFoundException ex) {
                 ex.printStackTrace();
                 return; // Exit the program
             }
             
             
             for (countyFips county : countyFipsList) {
                 System.out.println("Fips: " + county.getFips());
                 System.out.println("County: " + county.getCounty());
               
             }
             break;
             //user pressed three, reads and loads stateFips csv 
         case 3:
             List<stateFips> postalList = null;
             
             try {
                
                 postalList = stateFips.readPostalCode("stateFips.csv");
             } catch (FileNotFoundException ex) {
                 ex.printStackTrace();
                 return; // Exit the program
             }
             
             for (stateFips state : postalList) {
                 System.out.println("Fips: " + state.getPostal());
                 System.out.println("County: " + state.getState());
               
             }
             
             break;
             //user pressed 0, exits program
         case 0:
             System.out.println("goodbye");
             break;
             //user didn't put valid number
         default:
             System.out.println("Please choose something valid.");
     }

 } while (choice != 0);
 scanner.close();
	
	 
	}	 
}
