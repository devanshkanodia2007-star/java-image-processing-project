///// importing the needed package
import java.io.*;
import java.util.Scanner;
import java.awt.image.BufferedImage;

public class Main {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        ImageManager manager = new ImageManager();
        ImageFilters filters=new ImageFilters();

        System.out.println("=====JAVA IMAGE EDITOR=====");
        System.out.println("Enter the image path");

        String path = sc.nextLine();//inputting the image path

        BufferedImage image = manager.loadImage(path);

        if(image != null)
        {
            int choice=0;
            while(choice!=6)
            {
            System.out.println("\n =====IMAGE EDITOR MENU=====");
            System.out.println("1. Grayscale");
            System.out.println("2. Invert Colors");
            System.out.println("3. Sepia");
            System.out.println("4. Vinatge");
            System.out.println("5. Black and White");
            System.out.println("6. Exit");
            System.out.println("Enter your choice: ");
            choice=sc.nextInt();

            switch(choice)
            {
                case 1:
                    image=filters.grayscale(image);
                    System.out.println("Grayscale applied successfully!");
                    break;

                case 2:
                    image=filters.invertColors(image);
                    System.out.println("Invert Colors applied successfully!");
                    break;

                case 3:
                    image=filters.sepia(image);
                    System.out.println("Sepia applied successfully!");
                    break;

                case 4:
                    image=filters.vintage(image);
                    System.out.println("Vintage applied successfully!");
                    break;

                case 5:
                    image=filters.black_and_white(image);
                    System.out.println("Black & White applied successfully! ");
                    break;

                case 6:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }//switch case ends

            }//while loop ends
        }
        sc.close();
    }
}
