import java.awt.Color;
import java.awt.image.BufferedImage;
public class ImageFilters {
    
    //Converts the image into grayscale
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

                //applying sepia formula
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
     
    //Converts the image into grayscale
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

}