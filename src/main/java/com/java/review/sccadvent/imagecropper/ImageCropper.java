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

    private String getInputFolderPath(Scanner scanner) {
        // Input folder path
        System.out.println("Please enter the input folder path.");
        String inputFolderPath = scanner.next();
        System.out.println("Entered input folder path: " + inputFolderPath);
        if (!Files.isDirectory(Paths.get(inputFolderPath))) {
            System.out.println("Not a valid input folder path. Goodbye.");
            return null;
        }
        return inputFolderPath;
    }

    private String getOutputFolderPath(Scanner scanner) {
        // Output file path
        System.out.println("Now please enter the output folder path.");
        String outputFolderPath = scanner.next();
        System.out.println("Entered output folder path: " + outputFolderPath);
        if (!Objects.isNull(outputFolderPath) & !outputFolderPath.isBlank()) {
            return outputFolderPath;
        } else {
            return "";
        }
    }

    private int getImageWidth(Scanner scanner) {
        System.out.println("Enter image width.");
        int imageWidth = scanner.nextInt();
        System.out.println("Entered image width: " + imageWidth);
        return imageWidth;
    }

    private int getImageHeight(Scanner scanner) {
        System.out.println("Enter image height.");
        int imageHeight = scanner.nextInt();
        System.out.println("Entered image height: " + imageHeight);
        return imageHeight;
    }

    private void cropImages(String inputFolderPath, String outputFolderPath, int imageWidth, int imageHeight) {

        File[] filesArr = Paths.get(inputFolderPath).toFile().listFiles();
        for (File file : filesArr) {
            String absolutePath = file.getAbsolutePath();
            System.out.println("file: " + absolutePath);
            if (absolutePath.endsWith(".DS_Store"))
                continue;
            this.readCropAndWrite(file, outputFolderPath, imageWidth, imageHeight);


            BufferedImage originalImg;
            try {
                originalImg = ImageIO.read(file);
            } catch (IOException e) {
                e.printStackTrace();
                continue;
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

}
