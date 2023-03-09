package com.java.review.sccadvent.imagecropper;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.InputMismatchException;
import java.util.Objects;
import java.util.Scanner;

public class ImageCropper {

    public static void main(String[] args) {
        ImageCropper imageCropper = new ImageCropper();
        imageCropper.printInstructions();

        var scanner = new Scanner(System.in);

        String inputFolderPath = imageCropper.getInputFolderPath(scanner);
        if (Objects.isNull(inputFolderPath))
            return;

        String outputFolderPath = imageCropper.getOutputFolderPath(scanner);
        if (Objects.isNull(outputFolderPath))
            return;

        int imageWidth = imageCropper.getImageWidth(scanner);
        if (imageWidth == 0)
            return;

        int imageHeight = imageCropper.getImageHeight(scanner);
        if (imageHeight == 0)
            return;

        scanner.close();

        imageCropper.processImages(inputFolderPath, outputFolderPath, imageWidth, imageHeight);

        System.out.println("Success.");
    }

    private void printInstructions() {
        System.out.println("########################################");
        System.out.println("Example Inputs");
        System.out.println("\tA. Input folder path");
        System.out.println("\t\t/Users/bernard.castro/tmp/imagesIn");
        System.out.println("\tB. Output folder path");
        System.out.println("\t\t/Users/bernard.castro/tmp/imagesOut");
        System.out.println("\tC. Image width");
        System.out.println("\t\t600");
        System.out.println("\tD. Image height");
        System.out.println("\t\t600");
        System.out.println("########################################");
    }

    private String getInputFolderPath(Scanner scanner) {
        // Input folder path
        System.out.println("\nPlease enter the input folder path.");
        String inputFolderPath = scanner.next();
        if (!Files.isDirectory(Paths.get(inputFolderPath))) {
            System.err.println("Not a valid input folder path. Exiting.");
            scanner.close();
            return null;
        }
        return inputFolderPath;
    }

    private String getOutputFolderPath(Scanner scanner) {
        // Output file path
        System.out.println("\nNow please enter the output folder path.");
        String outputFolderPath = scanner.next();
        if (!Files.isDirectory(Paths.get(outputFolderPath))) {
            System.err.println("Not a valid output folder path. Exiting.");
            scanner.close();
            return null;
        }
        return outputFolderPath;
    }

    private int getImageWidth(Scanner scanner) {
        System.out.println("\nEnter image width.");
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            //e.printStackTrace();
            scanner.close();
            System.err.println("Non integer input. Exiting.");
            return 0;
        }
    }

    private int getImageHeight(Scanner scanner) {
        System.out.println("\nEnter image height.");
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            //e.printStackTrace();
            scanner.close();
            System.err.println("Non integer input. Exiting.");
            return 0;
        }
    }

    private void processImages(String inputFolderPath, String outputFolderPath, int imageWidth, int imageHeight) {

        File[] filesArr = Paths.get(inputFolderPath).toFile().listFiles();
        if (Objects.isNull(filesArr)) {
            return;
        }
        for (File file : filesArr) {
            System.out.println("file: " + file.getAbsolutePath());
            this.readCropAndWrite(file, outputFolderPath, imageWidth, imageHeight);
        }
    }

    private void readCropAndWrite(File file, String outputFolderPath, int imageWidth, int imageHeight) {
        // read
        BufferedImage originalImg = readImage(file);
        if (Objects.isNull(originalImg)) {
            System.out.println("Not an image.");
            return;
        }
        System.out.println("Original Image Dimension: " + originalImg.getWidth() + " x " + originalImg.getHeight());

        // recalculate width and height, whichever is lower
        if (imageWidth > originalImg.getWidth()) {
            imageWidth = originalImg.getWidth();
        }
        if (imageHeight > originalImg.getHeight()) {
            imageHeight = originalImg.getHeight();
        }

        // crop starting from 0,0 position
        BufferedImage croppedImage
                = originalImg.getSubimage(0, 0, imageWidth, imageHeight);

        System.out.println("Cropped Image Dimension: "
                + croppedImage.getWidth() + "x"
                + croppedImage.getHeight());

        // write to output folder
        writeImage(croppedImage, outputFolderPath, file);
    }

    private BufferedImage readImage(File file) {
        BufferedImage originalImg;
        try {
            originalImg = ImageIO.read(file);
        } catch (IOException e) {
            e.printStackTrace();
            originalImg = null;
        }
        return originalImg;
    }

    private void writeImage(BufferedImage croppedImage, String outputFolderPath, File file) {
        try {
            ImageIO.write(croppedImage, "jpg", new File(outputFolderPath, file.getName()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
