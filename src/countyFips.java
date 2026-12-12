import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class countyFips {
	 String fips;
     String county;
     String state;
     String population;
     
     /**
      * 
      * @param fips =fips of county
      * @param county = county of county
      * @param state = initialize state to this countyFips state
      */

     public countyFips(String fips, String county, String state) {
         this.fips = fips;
         this.county = county;
         this.state = state;
         this.population = ""; 
     }

     // Getter methods and setter methods
     public String getFips() {
         return this.fips;
     }

     public String getState() {
         return this.state;
     }

     public String getCounty() {
         return this.county;
     }

     public String getPopulation() {
         return this.population;
     }

     public void setPopulation(String population) {
         this.population = population;
     }
     /**
      * Read countyFips from csv file and return a list of countyFips fips, county, and state to write to the file.
     * @param path = path to file
      * @return = adds fips, county, and state to arrayslist. 
      * @throws FileNotFoundException = if file not found
      */
     
     public static List<countyFips> readCountyFips(String path) throws FileNotFoundException {
         List<countyFips> countyFipsList = new ArrayList<>();
         String line = "";
         String currentState = "";
         int currentFips = -1;

         try (BufferedReader br = new BufferedReader(new FileReader(path))) {

             while ((line = br.readLine()) != null) {
                 String[] values = line.split(",");
                 int fips = Integer.parseInt(values[0]);

                 if (fips % 1000 == 0) {
                     // It's a state
                     currentState = values[1];
                     currentFips = fips;
                 } else {
                     // It's a county
                     if (fips / 1000 != currentFips / 1000) {
                         // New state, add state information to the list
                         countyFipsList.add(new countyFips(Integer.toString(currentFips), null, currentState));
                         currentFips = fips / 1000 * 1000; // Update current state Fips
                     }

                     // Add county information to the list
                     countyFipsList.add(new countyFips(values[0], values[1], currentState));
                 }
             }

             // Add the last state to the list after the loop ends
             countyFipsList.add(new countyFips(Integer.toString(currentFips), null, currentState));

         } catch (FileNotFoundException ex) {
             ex.printStackTrace();
         } catch (IOException ex) {
             ex.printStackTrace();
         }

         return countyFipsList;
     }
     
   
     public static void crossRef(List<countyCoords> coordList, List<countyFips> countyFipsList) {
       	 for (countyCoords coord : coordList) {
                for (countyFips countyFips : countyFipsList) {
                    if (coord.getFips().equals(countyFips.getFips())) {
                        coord.setCounty(countyFips.getCounty());
                        coord.setState(countyFips.getState());
                        coord.setPostal(countyFips.getFips().substring(0, 2)); 
                    }
                }
            }
        }
}
