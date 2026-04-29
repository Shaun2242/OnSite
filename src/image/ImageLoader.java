package image;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * ImageLoader is responsible for loading image files into memory.
 * This class handles file validation, error checking, and image format support.
 * It follows the layered architecture by only handling image loading operations
 * without any graph processing or algorithm logic.
 * 
 * Responsibilities:
 * - Load images from file paths into BufferedImage objects
 * - Validate image file existence and readability
 * - Check for supported image formats
 * - Provide comprehensive error handling for file operations
 */
public class ImageLoader {

    /**
     * Loads an image from the specified file path.
     * Performs comprehensive validation including file existence, readability,
     * and format support before returning the BufferedImage.
     * 
     * @param filePath The absolute or relative path to the image file
     * @return BufferedImage containing the loaded image data
     * @throws IOException If file doesn't exist, can't be read, or format is unsupported
     * @throws IllegalArgumentException If filePath is null or empty
     */
    public BufferedImage loadImage(String filePath) throws IOException {
        // Validate input parameter
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }
        
        // Check if file exists on the filesystem
        File imageFile = new File(filePath);
        if (!imageFile.exists()) {
            throw new IOException("Image file does not exist: " + filePath);
        }
        
        // Verify file has read permissions
        if (!imageFile.canRead()) {
            throw new IOException("Cannot read image file: " + filePath);
        }
        
        // Attempt to read the image using ImageIO
        BufferedImage image = ImageIO.read(imageFile);
        if (image == null) {
            throw new IOException("Unsupported image format or corrupted file: " + filePath);
        }
        
        return image;
    }
    
    /**
     * Validates whether the given file path points to a supported image format.
     * This method checks file existence, file type, and extension validation
     * without actually loading the image content.
     * 
     * @param filePath The path to the file to validate
     * @return true if the file exists and has a supported image extension, false otherwise
     */
    public boolean isValidImageFile(String filePath) {
        // Check for null or empty path
        if (filePath == null || filePath.trim().isEmpty()) {
            return false;
        }
        
        // Verify file exists and is actually a file (not a directory)
        File imageFile = new File(filePath);
        if (!imageFile.exists() || !imageFile.isFile()) {
            return false;
        }
        
        // Check file extension against supported formats
        String fileName = imageFile.getName().toLowerCase();
        return fileName.endsWith(".jpg") || fileName.endsWith(".jpeg") || 
               fileName.endsWith(".png") || fileName.endsWith(".bmp") || 
               fileName.endsWith(".gif");
    }
}
