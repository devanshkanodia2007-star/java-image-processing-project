Java Image Processing Project
A Java-based command-line image editor that allows users to load an
image, apply image-processing operations, preview the result, and save
the processed image.
Features
Image Filters
- Grayscale
- Invert colors
- Sepia
- Vintage
- Black and white
- Blur
- Boundary detection using the Sobel operator
- Nebula Glow (custom purple-and-cyan color effect)
Image Transformations
- Rotate 90 degrees clockwise
- Rotate 90 degrees anticlockwise
- Flip horizontally
- Flip vertically
- Crop an image
Image Adjustments
- Brightness adjustment
Image Preview and Export
- Preview the processed image
- Save the processed image to a file
- Supported output formats depend on the export implementation (PNG,
  JPEG, and BMP are intended)
Technologies Used
- Language: Java
- Image processing: Java AWT and BufferedImage
- Image input/output: javax.imageio.ImageIO
- Editor: Visual Studio Code
- Version control: Git and GitHub
Project Structure
ImageProcessingProject/
└── src/
    ├── Main.java
    ├── ImageManager.java
    ├── ImageFilters.java
    ├── ImageTransformations.java
    ├── ImageAdjustments.java
    ├── ImageExporter.java
    └── ImagePreview.java
The project may contain additional classes as development continues.
Requirements
- Java Development Kit (JDK) installed
- Visual Studio Code or another Java IDE
- Java extension support in VS Code (if using VS Code)
How to Run
1. Clone the repository:
   git clone https://github.com/devanshkanodia2007-star/java-image-processing-project.git
2. Open the project folder in Visual Studio Code.
3. Open src/Main.java.
4. Compile the Java source files:
   javac src/*.java
5. Run the application:
   java -cp src Main
6. Enter the path of the image you want to edit when prompted.
If your IDE uses a different source or output folder, adjust the
compile and run commands accordingly.

How to Use
1. Start the application.
2. Enter the path to an image on your computer.
3. Choose an operation from the menu.
4. Follow any prompts, such as entering a brightness value or crop
   coordinates.
5. Preview the processed image if the preview option is available.
6. Use the save option to export the edited image to a new file.
Keep a copy of your original image before experimenting with multiple
operations.
Learning Goals
This project is being developed to practise:
- Java fundamentals and object-oriented programming
- Working with classes and methods
- 2D arrays and pixel manipulation
- RGB and image colour models
- Loops, conditionals, and mathematical operations
- File handling and image input/output
- Modular project design
- Git and GitHub workflow
Future Improvements
Planned improvements include:
- Undo and redo
- Reset to the original image
- Contrast and saturation controls
- Resize and 180-degree rotation
- Sharpening and additional filters
- Image histogram and colour analysis
- Better input validation and error handling
- Automated tests
- Batch image processing
Author
Devansh Kanodia

GitHub: @devanshkanodia2007-star

This project is a work in progress. Features and instructions may change
as development continues.
