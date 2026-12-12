import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



public class stateFips {
	String postal;
    String state;
    String population;
    /**
     * Constructor that initializes a stateFips with postal code and state information.
     *
     * @param postal The postal code of the state.
     * @param state  The name of the state.
     */
    public stateFips(String postal, String state) {
        this.postal = postal;
        this.state = state;
        this.population = ""; // Initialize population
    }
    
    //getter and setter method

    public String getPostal() {
        return this.postal;
    }

    public String getState() {
        return this.state;
    }

    public String getPopulation() {
        return this.population;
    }

    public void setPopulation(String population) {
        this.population = population;
    }
    /**
     * Read postal code and state from a file and return 
     *
     * @param path The path to the file containing postal code and state
     * @return A list of stateFips 
     * @throws FileNotFoundException If file not found.
     */
    
    public static List<stateFips> readPostalCode(String path) throws FileNotFoundException {
        List<stateFips> statePostalList = new ArrayList<>();
        String line = "";
        String currentState = "";
        int currentFips = -1;

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                statePostalList.add(new stateFips(values[0].trim(), values[1].trim()));
            }
        }
            

       catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        return statePostalList;
    }
    
    public static void crossRef(List<countyCoords> coordList, List<countyFips> countyFipsList, List<stateFips> postalList) {
        for (countyCoords coord : coordList) {
            for (countyFips countyFips : countyFipsList) {
                if (coord.getFips() != null && coord.getFips().equals(countyFips.getFips())) {
                    coord.setCounty(countyFips.getCounty());
                    coord.setState(countyFips.getState());
                    coord.setPostal(countyFips.getFips().substring(0, 2)); 
                }
            }
        }
    }
}
