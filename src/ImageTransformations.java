import java.awt.image.BufferedImage;

public class ImageTransformations {

    // Rotates the image 90 degrees clockwise by changing the position of each pixel
    public BufferedImage rotateClockwise(BufferedImage image) {

         if(image==null)
        {
            throw new IllegalArgumentException("NO image is loaded!");
        }
        // Getting the dimensions of the original image
        int width = image.getWidth();
        int height = image.getHeight();

        // Width and height are interchanged after a 90-degree rotation
        BufferedImage rotatedImage = new BufferedImage(
            height, width, BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                // Getting the pixel from its original position
                int pixel = image.getRGB(x, y);

                // Mapping the original coordinates to the new clockwise position
                int newX = height - 1 - y;
                int newY = x;

                // Placing the pixel at its new coordinates
                rotatedImage.setRGB(newX, newY, pixel);
            }
        }

        return rotatedImage;
    }

    // Rotates the image 90 degrees anticlockwise by changing the position of each pixel
    public BufferedImage rotateAnticlockwise(BufferedImage image) {

         if(image==null)
        {
            throw new IllegalArgumentException("NO image is loaded!");
        }
        // Getting the dimensions of the original image
        int width = image.getWidth();
        int height = image.getHeight();

        // Width and height are interchanged after a 90-degree rotation
        BufferedImage rotatedImage = new BufferedImage(
            height, width, BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                // Getting the pixel from its original position
                int pixel = image.getRGB(x, y);

                // Mapping the original coordinates to the new anticlockwise position
                int newX = y;
                int newY = width-1-x;

                // Placing the pixel at its new coordinates
                rotatedImage.setRGB(newX, newY, pixel);
            }
        }
        return rotatedImage;
    }

    // Flips the image horizontally, making the left side appear on the right
    public BufferedImage flipHorizontal(BufferedImage image) {
         if(image==null)
        {
            throw new IllegalArgumentException("NO image is loaded!");
        }

        int width = image.getWidth();
        int height = image.getHeight();

        // Creating a new image with the same dimensions as the original
        BufferedImage flippedImage = new BufferedImage(
            width, height, BufferedImage.TYPE_INT_ARGB
        );

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int pixel = image.getRGB(x, y);

                // Reversing the X-coordinate to flip the image horizontally
                int newX = width - 1 - x;
                int newY = y;

                flippedImage.setRGB(newX, newY, pixel);
            }
        }

        return flippedImage;
    }

    // Flips the image vertically, making the top side appear at the bottom
    public BufferedImage flipVertical(BufferedImage image) {

         if(image==null)
        {
            throw new IllegalArgumentException("NO image is loaded!");
        }
       
        int width = image.getWidth();
        int height = image.getHeight();

        // Creating a new image with the same dimensions as the original
        BufferedImage flippedImage = new BufferedImage(
            width, height, BufferedImage.TYPE_INT_ARGB
        );

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int pixel = image.getRGB(x, y);

                // Reversing the Y-coordinate to flip the image vertically
                int newX = x;
                int newY = height-1-y;

                flippedImage.setRGB(newX, newY, pixel);
            }
        }

        return flippedImage;
    }

    // CROPPING IMAGE
    // Crops a selected rectangular region from the original image
    public BufferedImage cropImage(
        BufferedImage image,
        int startX,
        int startY,
        int cropW,
        int cropH
    ) {

         if(image==null)
        {
            throw new IllegalArgumentException("NO image is loaded!");
        }

        int width = image.getWidth();
        int height = image.getHeight();

        // Checking whether the given coordinates and dimensions are valid
        if (startX < 0 || startY < 0 ||
            cropW <= 0 || cropH <= 0 ||
            startX >= width || startY >= height ||
            cropW > width - startX ||
            cropH > height - startY) {

            throw new IllegalArgumentException("Invalid crop dimensions or coordinates!");
        }

        // Creating a new image with the requested crop dimensions
        BufferedImage croppedImage = new BufferedImage(
            cropW,
            cropH,
            BufferedImage.TYPE_INT_ARGB
        );

        // Copying pixels from the selected region of the original image
        for (int y = 0; y < cropH; y++) {

            for (int x = 0; x < cropW; x++) {

                // Converting cropped-image coordinates to original-image coordinates
                int originalX = startX + x;
                int originalY = startY + y;

                int pixel = image.getRGB(originalX, originalY);

                // Placing the selected pixel into the new cropped image
                croppedImage.setRGB(x, y, pixel);
            }
        }

        return croppedImage;
    }
}
