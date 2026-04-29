package image;

/**
 *  * GENTS REMEMBER: This class has no knowledge of graphs or algorithms - it only
 * analyzes pixel data 
 * 
 * sso this class  extracts features from image pixels for our graph construction.
 * This class analyzes RGB values to determine traversability, intensity, and
 * suitability for pathfinding algorithms. It works at the pixel level and
 * provides us with a way for converting image data into graph nodes and edges.
 * 
 * Responsibilities i have compleeted:
 * - Extract intensity values from RGB pixel data
 * - Determine if pixels represent traversable areas (roads/paths)
 
 * - Provide normalized values for consistent processing
 * 

 */
public class ImageFeatureExtractor {

    /**
     * Extracts the average intensity from an RGB pixel value.
     * Uses the standardway of calculating/  determinng how bright a screen appears calculation by averaging RGB components.
     * 
     * @param rgb The  RGB value of the pixel( basically the collour of teh pixel)
     * @return The average intensity value (btween 0(black) and 255(white)
     */
    public double extractIntensity(int rgb) {
    	// as mentioned these are da standards used everywhere to extraact individual coolours from a given int repping RGB of the pixel
        int red = (rgb >> 16) & 0xFF;  
        int green = (rgb >> 8) & 0xFF;
        int blue = rgb & 0xFF;
        return (red + green + blue) / 3.0; // dividing by 3 bcoz we want the average of the three components to get the total brightness
    }
    
    /**
     * Determines if a pixel represents a traversable area (road/path).
     * Uses intensity thresholding to classify pixels as traversable or obstacles.
     * Higher intensity values typically represent roads/paths in aerial imagery.
     * 
     * @param rgb The RGB value of the pixel to analyze
     * @param threshold The minimum intensity value to consider traversable (btwn 0 and 255)
     * @return true if the pixel intensity exceeds the threshold, false otherwise
     */
    public boolean detectRoadPresence(int rgb, double threshold) {
        double intensity = extractIntensity(rgb);
        return intensity > threshold;
    }
    
    
    /**
     * Determines if a pixel is traversable for pathfinding purposes.
     * This is a convenience method that wraps detectRoadPresence for clarity.
     * 
     * @param rgb The RGB value of the pixel to check
     * @param threshold The intensity threshold for traversability
     * @return true if the pixel can be traversed, false otherwise
     */
    public boolean isTraversable(int rgb, double threshold) {
        return detectRoadPresence(rgb, threshold);
    }
    
    /**
     * Returns the normalized intensity value (0.0 to 1.0) for a pixel.
     * Normalization is just making numbers easier to work with by putting them on the same scale.
     * The raw intensity scale is 0–255. That number means nothing on its own without context.
     * Normalization is useful for consistent weight calculations and comparisons.  
     * It also simplifies further math as we know 0 is black and 1 is white , imagine if we had to work with the range of 0-255 so this makes it easier 
     * 
     * @param rgb The RGB value of the pixel
     * @return Normalized intensity value between 0.0 and 1.0
     */
    public double getNormalizedIntensity(int rgb) {
        return extractIntensity(rgb) / 255.0;
    }
    
}
