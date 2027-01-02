
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javax.imageio.ImageIO;

public class ImageExporter {

    public void saveImage(BufferedImage image, String originalPath,
                          Scanner sc) throws IOException {


                     if(image==null)
        {
            System.out.println("no image is loaded!");
            return;
        }
        // Get the original image folder
        File originalFile = new File(originalPath);
        File folder = originalFile.getParentFile();

        // Ask the user for the new filename
        System.out.println("Enter the name for your processed image:");
        String fileName = sc.nextLine().trim();

        if (fileName.isEmpty()) {
            System.out.println("Filename cannot be empty!");
            return;
        }

        // Ask the user to choose an image format
        System.out.println("\nChoose image format:");
        System.out.println("1. PNG");
        System.out.println("2. JPG");
        System.out.println("3. BMP");
        System.out.println("Enter format choice:");

        int formatChoice = sc.nextInt();
        sc.nextLine();

        String format;

        switch (formatChoice) {
            case 1:
                format = "png";
                break;

            case 2:
                format = "jpg";
                break;

            case 3:
                format = "bmp";
                break;

            default:
                System.out.println("Invalid format choice!");
                return;
        }

        // Create the output filename
        String newFileName = fileName + "." + format;

        // Save in the original image folder
        File outputFile;

        if (folder != null) {
            outputFile = new File(folder, newFileName);
        } else {
            outputFile = new File(newFileName);
        }

        // JPEG and BMP do not preserve transparency
        if (format.equals("jpg") || format.equals("bmp")) {

            BufferedImage rgbImage = new BufferedImage(
                image.getWidth(),
                image.getHeight(),
                BufferedImage.TYPE_INT_RGB
            );

            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    rgbImage.setRGB(x, y, image.getRGB(x, y));
                }
            }

            image = rgbImage;
        }

        // Save the processed image
        boolean saved = ImageIO.write(image, format, outputFile);

        if (saved) {
            System.out.println("Image saved successfully!");
            System.out.println("Location: " + outputFile.getAbsolutePath());
        } else {
            System.out.println("Unable to save the image!");
        }
    }
}
