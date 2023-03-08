package com.java.review.sccadvent.imagecropper;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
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
        if (outputFolderPath.isBlank())
            return;

        int imageWidth = imageCropper.getImageWidth(scanner);
        if (imageWidth == 0)
            return;

        int imageHeight = imageCropper.getImageHeight(scanner);
        if (imageHeight == 0)
            return;

        imageCropper.cropImages(inputFolderPath, outputFolderPath, imageWidth, imageHeight);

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
            System.out.println("Not a valid input folder path. Goodbye.");
            return null;
        }
        return inputFolderPath;
    }

    private String getOutputFolderPath(Scanner scanner) {
        // Output file path
        System.out.println("\nNow please enter the output folder path.");
        String outputFolderPath = scanner.next();
        if (!Objects.isNull(outputFolderPath) & !outputFolderPath.isBlank()) {
            return outputFolderPath;
        } else {
            return "";
        }
    }

    private int getImageWidth(Scanner scanner) {
        System.out.println("\nEnter image width.");
        int imageWidth = scanner.nextInt();
        return imageWidth;
    }

    private int getImageHeight(Scanner scanner) {
        System.out.println("\nEnter image height.");
        int imageHeight = scanner.nextInt();
        return imageHeight;
    }

    private void cropImages(String inputFolderPath, String outputFolderPath, int imageWidth, int imageHeight) {

        File[] filesArr = Paths.get(inputFolderPath).toFile().listFiles();
        for (File file : filesArr) {
            System.out.println("file: " + file.getAbsolutePath());
            this.readCropAndWrite(file, outputFolderPath, imageWidth, imageHeight);
        }
    }

    private void readCropAndWrite(File file, String outputFolderPath, int imageWidth, int imageHeight) {
        BufferedImage originalImg;
        try {
            originalImg = ImageIO.read(file);
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        if (Objects.isNull(originalImg)) {
            System.out.println("Not an image.");
            return;
        }
        System.out.println("Original Image Dimension: " + originalImg.getWidth() + " x " + originalImg.getHeight());
        if (imageWidth > originalImg.getWidth()) {
            imageWidth = originalImg.getWidth();
        }
        if (imageHeight > originalImg.getHeight()) {
            imageHeight = originalImg.getHeight();
        }

        BufferedImage croppedImage
                = originalImg.getSubimage(0, 0, imageWidth, imageHeight);

        System.out.println("Cropped Image Dimension: "
                + croppedImage.getWidth() + "x"
                + croppedImage.getHeight());
        try {
            ImageIO.write(croppedImage, "jpg", new File(outputFolderPath, file.getName()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
