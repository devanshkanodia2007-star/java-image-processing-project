# Java Image Processing Project

A command-line image editor built using Java. This project allows users to load images, apply different filters and transformations, adjust image properties, preview changes, and export processed images in multiple formats.

## Features

### 1\. Image Loading

- Load images using their file path.
- Validate image paths and file formats.
- Handle invalid or missing files.

### 2\. Image Filters

- Grayscale
- Invert Colors
- Sepia
- Vintage
- Black \& White
- Blur
- Midnight Chrome

### 3\. Image Transformations

- Rotate 90° Clockwise
- Rotate 90° Anticlockwise
- Horizontal Flip
- Vertical Flip
- Crop Image

### 4\. Image Adjustments

- Brightness Adjustment
- Brightness value validation

### 5\. Advanced Processing

- Boundary Detection using the Sobel operator.

### 6\. Image Preview

- Preview processed images through a separate image window.

### 7\. Image Export

- Save processed images in:
  - PNG
  - JPG
  - BMP

## Technologies Used

- **Programming Language:** Java
- **GUI/Image Preview:** Java Swing
- **Image Processing:** Java AWT and BufferedImage
- **Image Input/Output:** Java ImageIO
- **Development Environment:** Visual Studio Code

## Project Structure

``` text
Java-Image-Processing-Project/
│
├── Main.java
├── ImageManager.java
├── ImageFilters.java
├── ImageTransformations.java
├── ImageAdjustments.java
├── ImageExporter.java
├── ImagePreview.java
│
└── README.md
```

## How to Run

### Prerequisites

- Java Development Kit (JDK)
- Java compiler
- Visual Studio Code or any Java IDE

### Steps

1. Clone the repository:

``` bash
git clone https://github.com/devanshkanodia2007-star/java-image-processing-project.git
```

2. Open the project folder.
3. Compile the Java files:

``` bash
javac *.java
```

4. Run the application:

``` bash
java Main
```

5. Enter the path of the image you want to edit and choose operations from the menu.

## Error Handling

The project includes validation for:

- Invalid image paths.
- Unsupported image formats.
- Invalid brightness values.
- Invalid crop coordinates and dimensions.
- Missing loaded images.
- Invalid menu and export format choices.
- Empty export filenames.

## Learning Outcomes

Through this project, I explored and applied:

- Object-Oriented Programming in Java.
- Image representation using pixels and RGB values.
- Image manipulation using `BufferedImage`.
- Working with Java's AWT and ImageIO libraries.
- Implementing image filters and transformations.
- Input validation and error handling.
- Organising a Java project into multiple classes.

## Author

**Devansh Kanodia**

GitHub: [devanshkanodia2007-star](<https://github.com/devanshkanodia2007-star>)

---

*Built as a Java programming and image processing project.*
