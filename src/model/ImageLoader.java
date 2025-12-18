package model;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class ImageLoader {
    public static BufferedImage loadImage(String path) {
        try {
            InputStream is = ImageLoader.class.getResourceAsStream("/image" + path);
            if (is == null) {
                throw new IOException("Resource not found: /image" + path);
            }
            return ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error loading image: " + path);
            System.exit(1);
        }
        return null;

    }
}
