import java.awt.Color;
import java.awt.image.BufferedImage;
public class ImageFilters {
    
    //Converts the image into grayscale
    //By calculating avg of red,green and blue or using weighted method
    public BufferedImage grayscale(BufferedImage image)
    {
        int width=image.getWidth();
        int height=image.getHeight();

        for(int y=0;y<height;y++)
        {
            for(int x=0;x<width;x++)
            {
                Color color=new Color(image.getRGB(x,y),true);
                int red=color.getRed();
                int green=color.getGreen();
                int blue=color.getBlue();

                int gray=(int)(0.299*red + 0.587*green + 0.114*blue);
                Color newColor=new Color(gray,gray,gray,color.getAlpha());
                image.setRGB(x,y,newColor.getRGB());
            }
        }
        return image;
    }

    // converts the image into invert colors
    //creating negative effect by subtracting every rgb value from 255
    public BufferedImage invertColors(BufferedImage image)
    {
        int width=image.getWidth();
        int height=image.getHeight();

        for(int y=0;y<height;y++)
        {
            for(int x=0;x<width;x++)
            {
                Color color=new Color(image.getRGB(x,y),true);
                //creating their negatives
                int red=255-color.getRed();
                int green=255-color.getGreen();
                int blue=255-color.getBlue();

                Color newColor=new Color(red,green,blue,color.getAlpha());
                image.setRGB(x,y,newColor.getRGB());
            }
        }
        return image;
    }

    // converts the image into sepia
    //Applied using weighted rgb method to give a warm,old fashioned look
    public BufferedImage sepia(BufferedImage image)
    {
        int width=image.getWidth();
        int height=image.getHeight();

        for(int y=0;y<height;y++)
        {
            for(int x=0;x<width;x++)
            {
                Color color=new Color(image.getRGB(x,y),true);
                int red=color.getRed();
                int green=color.getGreen();
                int blue=color.getBlue();

                //applying sepia formula
                int newred=(int)(0.393*red + 0.769*green + 0.189*blue);
                int newgreen=(int)(0.349*red + 0.686*green + 0.168*blue);
                int newblue=(int)(0.272*red + 0.534*green + 0.131*blue);

                //USING MATH.MIN BECAUSE THE PIXEL VALUES SHOULD GO ABOVE 255
                newred=Math.min(255,newred);
                newgreen=Math.min(255,newgreen);
                newblue=Math.min(255,newblue);


                Color newColor=new Color(newred,newgreen,newblue,color.getAlpha());
                image.setRGB(x,y,newColor.getRGB());
            }
        }
        return image;
    }

    // converts the image into Vintage look
    // applied using weighted vintage formula and adding a slightly faded colour effect
    public BufferedImage vintage(BufferedImage image)
    {
        int width=image.getWidth();
        int height=image.getHeight();

        for(int y=0;y<height;y++)
        {
            for(int x=0;x<width;x++)
            {
                Color color=new Color(image.getRGB(x,y),true);
                int red=color.getRed();
                int green=color.getGreen();
                int blue=color.getBlue();

                //applying vintage  formula
                int newred=(int)(0.9*red + 20);
                int newgreen=(int)(0.85*green + 12);
                int newblue=(int)(0.75*blue + 5);

                //USING MATH.MIN BECAUSE THE PIXEL VALUES SHOULD GO ABOVE 255
                newred=Math.min(255,newred);
                newgreen=Math.min(255,newgreen);
                newblue=Math.min(255,newblue);


                Color newColor=new Color(newred,newgreen,newblue,color.getAlpha());
                image.setRGB(x,y,newColor.getRGB());
            }
        }
        return image;
    }
     
    //Converts the image into balck and white
    //applied using a threshold,pixels above threshold changed to white and below are changed to black
    public BufferedImage black_and_white(BufferedImage image)
    {
        int width=image.getWidth();
        int height=image.getHeight();

        int threshold=128;

        for(int y=0;y<height;y++)
        {
            for(int x=0;x<width;x++)
            {
                Color color=new Color(image.getRGB(x,y),true);
                int red=color.getRed();
                int green=color.getGreen();
                int blue=color.getBlue();

                // applying black white formula 
                int gray=(red + green + blue)/3;
                int value;
                if(gray >= threshold)
                    value=255;
                else
                    value=0;

                Color newColor=new Color(value,value,value,color.getAlpha());
                image.setRGB(x,y,newColor.getRGB());
            }
        }
        return image;
    }

    // Applies average blur to the image
    //By avg of rgb values of the neighbourhood pixels in a 3x3 area
public BufferedImage blurImage(BufferedImage image) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage blurredImage = new BufferedImage(
        width, height, BufferedImage.TYPE_INT_ARGB
    );

    // Traverse every pixel
    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int redSum = 0;
            int greenSum = 0;
            int blueSum = 0;

            // Visit the 3x3 neighbourhood(using kernel's method of 3x3 matrix average)
            for (int dy = -1; dy <= 1; dy++) {

                for (int dx = -1; dx <= 1; dx++) {//these both loops create nine positions to visit

                    // min and max for edge detection
                    int nx = Math.max(0, Math.min(width - 1, x + dx));
                    int ny = Math.max(0, Math.min(height - 1, y + dy));

                    Color neighbor = new Color(
                        image.getRGB(nx, ny), true
                    );

                    redSum += neighbor.getRed();
                    greenSum += neighbor.getGreen();
                    blueSum += neighbor.getBlue();
                }
            }

            // Calculate average RGB values
            int red = redSum / 9;
            int green = greenSum / 9;
            int blue = blueSum / 9;

            // Preserve the original pixel's alpha
            int alpha = new Color(image.getRGB(x, y), true).getAlpha();

            Color blurredColor = new Color(red, green, blue, alpha);

            blurredImage.setRGB(x, y, blurredColor.getRGB());
        }
    }

    return blurredImage;
}

// boundary detection

    // Detects the boundaries of objects using the Sobel edge detection method
    public BufferedImage boundaryDetection(BufferedImage image) {

        int width = image.getWidth();
        int height = image.getHeight();

        // Creating a new image to store the detected boundaries
        BufferedImage boundaryImage = new BufferedImage(
            width, height, BufferedImage.TYPE_INT_ARGB
        );

        // Sobel kernel for detecting horizontal brightness changes
        int[][] Gx = {
            {-1, 0, 1},
            {-2, 0, 2},
            {-1, 0, 1}
        };

        // Sobel kernel for detecting vertical brightness changes
        int[][] Gy = {
            {-1, -2, -1},
            { 0,  0,  0},
            { 1,  2,  1}
        };

        // Skipping the outermost pixels because they don't have a complete 3x3 neighbourhood
        for (int y = 1; y < height - 1; y++) {

            for (int x = 1; x < width - 1; x++) {

                int sumX = 0;
                int sumY = 0;

                // Checking the 3x3 neighbourhood around the current pixel
                for (int dy = -1; dy <= 1; dy++) {

                    for (int dx = -1; dx <= 1; dx++) {

                        Color color = new Color(
                            image.getRGB(x + dx, y + dy), true
                        );

                        // Converting the neighbouring pixel into grayscale
                        int gray = (int)(
                            0.299 * color.getRed() +
                            0.587 * color.getGreen() +
                            0.114 * color.getBlue()
                        );

                        // Applying both Sobel kernels to the brightness value
                        sumX += gray * Gx[dy + 1][dx + 1];
                        sumY += gray * Gy[dy + 1][dx + 1];
                    }
                }

                // Combining horizontal and vertical gradients to find edge strength
                int magnitude = (int)Math.sqrt(
                    sumX * sumX + sumY * sumY
                );

                // Keeping the resulting pixel value within the valid RGB range
                magnitude = Math.min(255, magnitude);

                // Strong edges appear white while areas without edges appear black
                Color newColor = new Color(
                    magnitude, magnitude, magnitude
                );

                boundaryImage.setRGB(x, y, newColor.getRGB());
            }
        }

        return boundaryImage;
    }


    // NEBULA GLOW EFFECT
    // Creates a dreamy neon effect using purple shadows and cyan highlights
    public BufferedImage nebulaGlow(BufferedImage image) {

        //getting their dimensions
        int width = image.getWidth();
        int height = image.getHeight();

        // Creating a separate image to store the final effect
        BufferedImage filteredImage = new BufferedImage(
            width, height, BufferedImage.TYPE_INT_ARGB
        );

        // Going through every pixel of the original image
        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                Color color = new Color(image.getRGB(x, y), true);

                int red = color.getRed();
                int green = color.getGreen();
                int blue = color.getBlue();
                int alpha = color.getAlpha();

                // Finding how bright the current pixel is so that we can decide where to add purple and where to add cyan to create that glow
                double brightness = 0.299 * red
                                  + 0.587 * green
                                  + 0.114 * blue;

                // Converting brightness into a value between 0 and 1
                double light = brightness / 255.0;

                // Dark pixels receive more purple, while bright pixels receive more cyan
                // because when light is 1 shadow is 0 and vice versa
                double shadow = 1.0 - light;
                double highlight = light;

                // Increasing contrast to make the image look more cinematic
                // 128 is our midpoint
                red = (int)((red - 128) * 1.12 + 128);
                green = (int)((green - 128) * 1.12 + 128);
                blue = (int)((blue - 128) * 1.12 + 128);

                // Keeping RGB values within the valid range
                red = Math.max(0, Math.min(255, red));
                green = Math.max(0, Math.min(255, green));
                blue = Math.max(0, Math.min(255, blue));

                // Adding purple tones to darker areas
                //purple is a combination of red and blue
                red += (int)(25 * shadow);
                blue += (int)(40 * shadow);

                // Adding cyan tones to brighter areas
                //cyan is a combination of green and blue
                green += (int)(25 * highlight);
                blue += (int)(35 * highlight);

                // Making sure the final colour values stay between 0 and 255
                red = Math.max(0, Math.min(255, red));
                green = Math.max(0, Math.min(255, green));
                blue = Math.max(0, Math.min(255, blue));

                // Creating the final pixel while preserving transparency
                Color newColor = new Color(red, green, blue, alpha);

                filteredImage.setRGB(x, y, newColor.getRGB());
            }
        }

        return filteredImage;
    }


}