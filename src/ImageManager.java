
///// importing the needed package
import java.io.*;
import java.awt.Color;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class ImageManager {
    private BufferedImage image;//stored the image

    // stores the image dimensions
    private int width;
    private int height;

    public BufferedImage loadImage(String path) throws IOException//bufferedImage is the return type
    {
        File file = new File(path);// file is the File object

        if(!file.exists())//if file doesnt exists inforns the user
        {
            System.out.println("File not found!");
            return null;
        }
        
        if(!file.isFile())//if file is not file then  informs the user
        {
            System.out.println("Please enter a valid file path! ");
            return null;
        }

        image = ImageIO.read(file);//reads the image
        if(image == null)//checking the image
        {
            System.out.println("Invalid image format!");
            return null;
        }

        width = image.getWidth();
        height = image.getHeight();

        System.out.println("Image loaded successfully !");
        return image;
    }
    public void updateImage(BufferedImage image){
        this.image=image;
        this.width=image.getWidth();
        this.height=image.getHeight();
    }

    public int getWidth()//Returns image width
    {
        return width;
    }

    public int getHeight()//Returns image height
    {
        return height;
    }

    public BufferedImage getImage()//Returns the currently loaded image
    {
        return image;
    }

    //Reads the pixel at the given position
    public int getPixel(int x, int y) {

        if(image == null || x < 0 || y < 0 ||
           x >= width || y >= height) {
            throw new IllegalArgumentException("Invalid pixel coordinates!");
        }

        return image.getRGB(x, y);
    }

    // Extracts RGB values from a pixel
    public Color getPixelColor(int x, int y) {

        int pixel = getPixel(x, y);

        return new Color(pixel, true);//true for including alpha transperancy
    }

    // Displays RGB values only when explicitly requested
    public void displayPixelColor(int x, int y) {

        Color color = getPixelColor(x, y);

        System.out.println("Red: " + color.getRed());
        System.out.println("Green: " + color.getGreen());
        System.out.println("Blue: " + color.getBlue());
        System.out.println("Alpha:"+ color.getAlpha());
    }

    //modifying a pixel at the given coordinates
    public void setPixel(int x,int y,Color color)
    {
        if(image == null || color == null || y < 0 || x < 0 ||
           x >= width || y >= height)
        {
            throw new IllegalArgumentException("Invalid coordinates or color!");
        }

        image.setRGB(x, y, color.getRGB());
    }
}
