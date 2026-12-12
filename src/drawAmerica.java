import java.awt.Color;
import java.awt.Graphics;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class drawAmerica extends JFrame {
	  private List<double[]> allXCoordinates = new ArrayList<>();
	    private List<double[]> allYCoordinates = new ArrayList<>();
	    private List<Integer> allPopulations = new ArrayList<>();
	    
	    // Constructor to initialize the coordinates and populations
	    public drawAmerica(List<double[]> allXCoordinates, List<double[]> allYCoordinates, List<Integer> allPopulations) {
	        this.allXCoordinates = allXCoordinates;
	        this.allYCoordinates = allYCoordinates;
	        this.allPopulations = allPopulations;

	        //creates frame to draw americas
	        setTitle("Draw America");
	        setSize(2000, 800); 
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        DrawPanel drawPanel = new DrawPanel();
	        add(drawPanel);
	    }

	    private class DrawPanel extends JPanel {

	        @Override
	        protected void paintComponent(Graphics g) {
	            super.paintComponent(g);

	            // Find min and max to scale position
	            double minX = findMin(allXCoordinates);
	            double maxX = findMax(allXCoordinates);
	            double minY = findMin(allYCoordinates);
	            double maxY = findMax(allYCoordinates);

	            // Adjust scale 
	            int scale = calcScaling(minX, maxX, minY, maxY);

	            for (int i = 0; i < allXCoordinates.size(); i++) {
	                double[] xCoordinates = allXCoordinates.get(i);
	                double[] yCoordinates = allYCoordinates.get(i);

	                int[] changeX = flipAndScale(xCoordinates, minX, scale, true);
	                int[] changeY = flipAndScale(yCoordinates, minY, scale, false);

	                // Get the population for the current county
	                int population = allPopulations.get(i);

	                // Calculate shade of blue on the population
	                float shade = (float) (population - getMinPopulation()) / (getMaxPopulation() - getMinPopulation());
	                Color countyColor = new Color(0, 0, 255, (int) (shade*255));
	                g.setColor(countyColor);
	                g.fillPolygon(changeX, changeY, xCoordinates.length);
	                
	                g.setColor(Color.BLACK);
	                g.drawPolygon(changeX, changeY, xCoordinates.length);
	            }
	        }
	        //method to find min population
	        private int getMinPopulation() {
	            int minPopulation = Integer.MAX_VALUE;
	            for (int population : allPopulations) {
	                if (population < minPopulation) {
	                    minPopulation = population;
	                }
	            }
	            return minPopulation;
	        }
	        //method to find max population
	        private int getMaxPopulation() {
	            int maxPopulation = Integer.MIN_VALUE;
	            for (int population : allPopulations) {
	                if (population > maxPopulation) {
	                    maxPopulation = population;
	                }
	            }
	            return maxPopulation;
	        }
	        //method to find min coords
        private double findMin(List<double[]> valuesList) {
            double theMax = Double.MAX_VALUE;
            for (double[] values : valuesList) {
                for (double value : values) {
                    if (value < theMax) {
                        theMax = value;
                    }
                }
            }
            return theMax;
        }
        //method to find max coords
        private double findMax(List<double[]> valuesList) {
            double theMin = Double.MIN_VALUE;
            for (double[] values : valuesList) {
                for (double value : values) {
                    if (value > theMin) {
                        theMin = value;
                    }
                }
            }
            return theMin;
        }

        private int calcScaling(double minX, double maxX, double minY, double maxY) {
            double widthRatio = getWidth() / (maxX - minX);
            double heightRatio = getHeight() / (maxY - minY);
            // makes sure everything fits
            return (int) (Math.min(widthRatio, heightRatio) * 2);//doubles everything by 2
        }

        private int[] flipAndScale(double[] values, double minValue, int scale, boolean isItX) {
        	//does the scaling
            int[] result = new int[values.length];
            for (int i = 0; i < values.length; i++) {
                result[i] = (int) (((values[i] - minValue) * scale));
                
               
                if (!isItX) {
                    result[i] = getHeight() - result[i]; // Flip Y coordinate so it wont be upside down
                }
            }
            return result;
        }
    }

    public static void main(String[] args) {
      //creates arraylist of coords and population
    	List<double[]> allXCoordinates = new ArrayList<>();
        List<double[]> allYCoordinates = new ArrayList<>();
        List<Integer> allPopulations = new ArrayList<>();

        

        try {
        	//reads file
            List<countyCoords> coordsList = countyCoords.readCountyCoordsTXT("countyCoords.txt");

            //loops every coord and population
            for (countyCoords countyCoord : coordsList) {
                allXCoordinates.add(countyCoord.getXCoords());
                allYCoordinates.add(countyCoord.getYCoordinates());
                allPopulations.add(countyCoord.getMapPopulation()[0]);
            }
//adds every coord and population to darAmerica
            drawAmerica frame = new drawAmerica(allXCoordinates, allYCoordinates, allPopulations);
            frame.setVisible(true);

            
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}