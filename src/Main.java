
///// importing the needed package
import java.io.*;
import java.util.Scanner;
import java.awt.image.BufferedImage;

// Main class responsible for running the Image Editor
public class Main {
    public static void main(String[] args) throws IOException {

        // Scanner is used to take input from the user
        Scanner sc = new Scanner(System.in);

        // Creating objects of different classes to access their methods
        ImageManager manager = new ImageManager();
        ImageFilters filters=new ImageFilters();
        ImageTransformations transformations=new ImageTransformations();
        ImageAdjustments adjustments=new ImageAdjustments();
        ImagePreview preview=new ImagePreview();
        ImageExporter exporter=new ImageExporter();

        System.out.println("=====JAVA IMAGE EDITOR=====");
        System.out.println("Enter the image path");

        String path = sc.nextLine();//taking the image path from the user

        // Loading the image before displaying the menu
        BufferedImage image = manager.loadImage(path);

        if(image != null)
        {
            int choice=0;

            // Menu keeps running until the user selects Exit
            while(choice!=16)
            {
            System.out.println("\n =====IMAGE EDITOR MENU=====");
            System.out.println("1. Grayscale");
            System.out.println("2. Invert Colors");
            System.out.println("3. Sepia");
            System.out.println("4. Vintage");
            System.out.println("5. Black and White");
            System.out.println("6. Rotate 90 Degrees Clockwise");
            System.out.println("7. Rotate 90 Degrees Anticlockwise");
            System.out.println("8. Adjust brightness");
            System.out.println("9. Horizontal Flip");
            System.out.println("10. Vertical Flip");
            System.out.println("11. Blur");
            System.out.println("12. Crop Image");
            System.out.println("13. Boundary Detection");
            System.out.println("14. Midnight Chrome");
            System.out.println("15. Save Processed Image");
            System.out.println("16. Exit");
            System.out.println("Enter your choice: ");
            choice=sc.nextInt();
        
            // Performs the operation based on the user's menu choice
            switch(choice)
            {
                case 1:
                    image=filters.grayscale(image);
                      manager.updateImage(image);
                    System.out.println("Grayscale applied successfully!");
                    preview.showPreview(image);
                    break;

                case 2:
                    image=filters.invertColors(image);
                      manager.updateImage(image);
                    System.out.println("Invert Colors applied successfully!");
                     preview.showPreview(image);
                    break;

                case 3:
                    image=filters.sepia(image);
                      manager.updateImage(image);
                    System.out.println("Sepia applied successfully!");
                     preview.showPreview(image);
                    break;

                case 4:
                    image=filters.vintage(image);
                      manager.updateImage(image);
                    System.out.println("Vintage applied successfully!");
                     preview.showPreview(image);
                    break;

                case 5:
                    image=filters.black_and_white(image);
                      manager.updateImage(image);
                    System.out.println("Black & White applied successfully! ");
                     preview.showPreview(image);
                    break;

                case 6:
                    image=transformations.rotateClockwise(image);
                      manager.updateImage(image);
                    System.out.println("Image rotated 90 degrees clockwise successfully! ");
                     preview.showPreview(image);
                    break;

                case 7:
                    image=transformations.rotateAnticlockwise(image);
                      manager.updateImage(image);
                    System.out.println("Image rotated 90 degrees Anticlockwise successfully! ");
                     preview.showPreview(image);
                    break;
                
                case 8:
                    System.out.println("Enter the brightness value (-255 to 255): ");
                    int brightness=sc.nextInt();
                    if(brightness< -255 || brightness>255)
                    {
                        System.out.println("Invalid brightness value|Enter a value in range(-255,255)");
                        break;
                    }
                    image=adjustments.adjustBrightness(image,brightness);
                      manager.updateImage(image);
                    System.out.println("Brightness adjusted successfully! ");
                     preview.showPreview(image);
                    break;

                case 9 :
                    image=transformations.flipHorizontal(image);
                      manager.updateImage(image);
                    System.out.println("Image Horizontal flipped successfully! ");
                     preview.showPreview(image);
                    break;

                case 10:
                    image=transformations.flipVertical(image);
                      manager.updateImage(image);
                    System.out.println("Image Vertical flipped successfully! ");
                     preview.showPreview(image);
                    break;

                case 11:
                    image=filters.blurImage(image);
                      manager.updateImage(image);
                    System.out.println("Image Blurred successfully! ");
                     preview.showPreview(image);
                    break;
                
                case 12:

                    System.out.println("Enter startingX , StartingY,Cropwidth and cropHeight ");
                    int startX=sc.nextInt();
                    int startY=sc.nextInt();
                    int cropW=sc.nextInt();
                    int cropH=sc.nextInt();

                    // Calling the transformations class to crop the image
                    try{
                    image=transformations.cropImage(image,startX,startY,cropW,cropH);
                      manager.updateImage(image);
                    System.out.println("Image cropped successfully !");
                     preview.showPreview(image);
                    }
                    catch(IllegalArgumentException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 13:
                    image = filters.boundaryDetection(image);
                      manager.updateImage(image);
                    System.out.println("Boundary detection applied successfully!");
                     preview.showPreview(image);
                    break;

                case 14:
                    image=filters.midnightChrome(image);
                      manager.updateImage(image);
                    System.out.println("Midnight Chrome applied successfully !");
                     preview.showPreview(image);
                    break;

                case 15:
                    sc.nextLine();
                    exporter.saveImage(image, path, sc);
                    break;

                case 16:
                    System.out.println("Exiting application...");
                    break;
                
                default:
                    System.out.println("Invalid choice!");
            }//switch case ends

            }//while loop ends
        }

        // Closing Scanner after the application finishes
        sc.close();
    }
}
