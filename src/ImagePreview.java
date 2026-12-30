
import java.awt.Desktop;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ImagePreview {

    public void showPreview(BufferedImage image) throws IOException {

        // Create a temporary file to store the preview
        File previewFile = File.createTempFile("image_preview_", ".png");

        // Save the processed image temporarily
        ImageIO.write(image, "png", previewFile);

        // Open the preview using the default image viewer
        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().open(previewFile);
            System.out.println("Preview opened successfully!");
        } else {
            System.out.println("Preview is not supported on this system.");
        }
    }
}
