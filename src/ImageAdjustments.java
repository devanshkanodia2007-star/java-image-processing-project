import java.awt.Color;
import java.awt.image.BufferedImage;

public class ImageAdjustments {

    // Adjusts image brightness 
    public BufferedImage adjustBrightness(BufferedImage image, int brightness) {

        if(brightness<-255 || brightness>255)//checking brightness value is in between -255 to 255
        {
            System.out.println("Invalid brightness value! Enter a value between -255 and 255");
            return image;
        }
        int width = image.getWidth();
        int height = image.getHeight();

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                Color color = new Color(image.getRGB(x, y), true);

                //getting colour values
                int red = color.getRed();
                int green = color.getGreen();
                int blue = color.getBlue();

                //Adjusting the brightness of the image
                int newRed = Math.min(255, Math.max(0, red + brightness));
                int newGreen = Math.min(255, Math.max(0, green + brightness));
                int newBlue = Math.min(255, Math.max(0, blue + brightness));

                Color newColor = new Color(newRed, newGreen, newBlue, color.getAlpha());
                image.setRGB(x, y, newColor.getRGB());
            }
        }
        return image;
    }


    
}
