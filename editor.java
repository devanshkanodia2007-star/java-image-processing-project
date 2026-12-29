import java.io.*;
import java.awt.Color;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
public class editor
{
    static  BufferedImage grayscale(BufferedImage image)
    {
            int width=image.getWidth();
            int height=image.getHeight();
             for(int y=0;y<height;y++)// rows as in pixels the height is rows
            {
                for(int x=0;x<width;x++)//columns as in pixels width is columns
                {
                  Color c=new Color(image.getRGB(x,y));
                  int r=c.getRed();
                  int g=c.getGreen();
                  int b=c.getBlue();
                  
                  int gray=(r+g+b)/3;
                  Color newcolor=new Color(gray,gray,gray);
                  image.setRGB(x,y,newcolor.getRGB());
                }
            }
            return image;
    }
    public static void main(String[] args) throws IOException {
        File file=new File("C:\\Users\\Dell\\Desktop\\image\\dev.jpeg");// class object=new class(image path in string)
        BufferedImage image=ImageIO.read(file);// bufferedimage object=ImageIo.read(obeject of File which i used as file)
        if(image==null)
            {
                System.out.println("Invalid Format");
                return;
            } 
            int width=image.getWidth();
            int height=image.getHeight();
            System.out.println("Width:"+ width);
            System.out.println("Height:"+ height);

            // Save image
            ImageIO.write(image,"png",new File("C:\\Users\\Dell\\Desktop\\image\\output.png"));// saving image as new image with ImageIO.write(bufferedimage object,format in string,new file(path wth new image name))

            //accessing  a pixel
            Color c=new Color(image.getRGB(0,0));//Color obejct=new Color(bufferedimage object.getRGB(col,row))
            int r=c.getRed();
            int g=c.getGreen();
            int b=c.getBlue();
            System.out.println(r+" "+b+" "+g);

            //modify the image
            Color red=new Color(255,0,0);// creating new color asred ..... Color variable name=new Color(rgb value)
            for(int y=0;y<Math.min(100,height);y++)// rows as in pixels the height is rows
            {
                for(int x=0;x<Math.min(100,width);x++)//columns as in pixels width is columns
                {
                    image.setRGB(x,y,red.getRGB());
                }
            }
            ImageIO.write(image,"png",new File("C:\\Users\\Dell\\Desktop\\image\\red.png"));

            image=ImageIO.read(file);
            Color blue=new Color(0,0,255);// creating new color asred ..... Color variable name=new Color(rgb value)
            for(int y=0;y<height;y++)// rows as in pixels the height is rows
            {
                for(int x=0;x<width;x++)//columns as in pixels width is columns
                {
                    if(Math.abs(x-y)<=5)
                    image.setRGB(x,y,blue.getRGB());
                }
            }
            ImageIO.write(image,"png",new File("C:\\Users\\Dell\\Desktop\\image\\blue.png"));


            BufferedImage grayImage=grayscale(image);
            ImageIO.write(grayImage,"png",new File("C:\\Users\\Dell\\Desktop\\image\\gray.png"));
            System.out.println("Grayscale image saved!");
    }
}