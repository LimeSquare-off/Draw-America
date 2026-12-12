import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class countyCoords {
	
	 private double[] xCoords;
	 private double[] yCoords;
	 String fips;
     String population;
     String coordinates;
     String state;
     String county;
     String postal;
     private int[] mapPopulation;
     
 /**
  * Constructor that initializes countyCoords object w/ fips, population, and coordinates.
  * @param fips = fips of county
  * @param population = population of county
  * @param coordinates = coords of county
  */
     public countyCoords(String fips, String population, String coordinates) {
         this.fips = fips;
         this.population = population;
         this.mapPopulation = new int[]{Integer.parseInt(population)};
         this.coordinates = coordinates;
         this.state = "";
         this.county = "";
         this.postal = "";
         sortCoords();
     }
     
     // Getter methods and setter methods
     
     public String getCountyName() {
         return this.county;
     }
     public String getPostal() {
         return this.postal;
     }

     public String getState() {
         return this.state;
     }

     public String getPopulation() {
         return this.population;
     }
     
     public int[] getMapPopulation() {
         return this.mapPopulation;
     }

     public String getFips() {
         return this.fips;
     }

     public void setState(String state) {
         this.state = state;
     }
     
     public void setCounty(String county) {
         this.county = county;
     }
     public void setPostal(String postal) {
         this.postal = postal;
     }

		public void setPopulation(String population) {
			 this.population = population;
		}
    
    /**
     * 
     * Read county coordinates from txt file and return a list of countyCoords fips, population, and coords to write to the file.
     * @param path = path to file
     * @return = adds fips, population, and coords to arrayslist. 
     * @throws FileNotFoundException = if file not found
     */
    public static List<countyCoords> readCountyCoordsTXT(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner scanFile;
        List<countyCoords> countyCoordsList = new ArrayList<>();

        if (file.exists()) {
            scanFile = new Scanner(file);
            while (scanFile.hasNext()) {
                String fips = scanFile.nextLine().trim();
                String population = scanFile.nextLine().trim();
                String coords = scanFile.nextLine().trim();
                countyCoords coord = new countyCoords(fips, population, coords);
                countyCoordsList.add(coord);
            }
            scanFile.close();
        } else {
            System.out.println("File doesn't exist");
        }

        return countyCoordsList;
    }
/**
 * Write a list of countyCoords fips, population, and coords to write to the file.
 * @param path = path to file
 * @param coordsList = list of countyCoords fips, population, and coords to write to the file.
 * @throws FileNotFoundException = if file not fount
 */
    public static void writeCoordsToFile(String path, List<countyCoords> coordsList) throws FileNotFoundException {
        PrintWriter printToFile = new PrintWriter(path);
        for (countyCoords coord : coordsList) {
            printToFile.println(coord.fips);
            printToFile.println(coord.population);
            printToFile.println(coord.coordinates);
        }
        printToFile.close();
        }
    
    /**
     * Update the population in countyCoords fips, population, and coords
     * @param coordList = list of countyCoords fips, population, and coords
     * @param countyName = name of the county to update
     * @param state = name of state of the county to update.
     * @param newPopulation = new population value
     * @return = update is successful, doesnt if fails
     */
    
    private static boolean updatePopulation(List<countyCoords> coordList, String countyName, String state, String newPopulation) {
        for (countyCoords coord : coordList) {
            if (coord.getCountyName().equalsIgnoreCase(countyName) && coord.getState().equalsIgnoreCase(state)) {
                coord.setPopulation(newPopulation);
                return true;
            }
        }
        return false;
    }

    /**
     * cross-reference countyCoords with countyFips and stateFips
     * @param coordList = list of countyCoords fips, population, and coords
     * @param countyFipsList = list of countyFips fips, county, and state
     * @param postalList = list of postal and state
     */
    public static void crossRef(List<countyCoords> coordList, List<countyFips> countyFipsList, List<stateFips> postalList) {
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
    
    private void sortCoords() {
	    String[] coordArray = this.coordinates.split(" ");
	    xCoords = new double[coordArray.length];
	    yCoords = new double[coordArray.length];

	    for (int i = 0; i < coordArray.length; i++) {
	        String[] xy = coordArray[i].split(",");
	        xCoords[i] = Double.parseDouble(xy[0]);
	        yCoords[i] = Double.parseDouble(xy[1]);
	    }
	}
    
    /**
     * 
     * @return = array of xCoordinates.
     */
    public double[] getXCoords() {
        String[] coordinatesArray = this.coordinates.split(" ");
        double[] xCoordinates = new double[coordinatesArray.length];

        for (int i = 0; i < coordinatesArray.length; i++) {
            String[] xy = coordinatesArray[i].split(",");
            xCoordinates[i] = Double.parseDouble(xy[0]);
        }

        return xCoordinates;
    }
    
    /**
     * 
     * @return = array of yCoordinates.
     */

    public double[] getYCoordinates() {
        String[] coordinatesArray = this.coordinates.split(" ");
        double[] yCoordinates = new double[coordinatesArray.length];

        for (int i = 0; i < coordinatesArray.length; i++) {
            String[] xy = coordinatesArray[i].split(",");
            yCoordinates[i] = Double.parseDouble(xy[1]);
        }

        return yCoordinates;
    }
    
}
