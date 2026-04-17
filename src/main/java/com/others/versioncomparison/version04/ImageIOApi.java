package com.others.versioncomparison.version04;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;

public class ImageIOApi {

    public static void main(String[] args) {

        BufferedImage image = null;

        try {

            URL url = new URL("https://www.giftcardmall.com/App_Themes/GCM/img/logo.png");
            image = ImageIO.read(url);

            ImageIO.write(image, "jpg", new File("./src/main/versionscomparison/com/java/version04/images", "imageOut.jpg"));
            ImageIO.write(image, "gif", new File("./src/main/versionscomparison/com/java/version04/images", "imageOut.gif"));
            ImageIO.write(image, "png", new File("./src/main/versionscomparison/com/java/version04/images", "imageOut.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Done");
    }

}
