
package slidecapture;

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class ImageStorage {

    private final File folder;
    private int imageCounter = 0;

    public ImageStorage() {

        folder = new File("captures");

        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    public void saveImage(BufferedImage image) throws IOException {

        imageCounter++;

        String fileName = String.format(
                "diapositiva_%03d.png",
                imageCounter
        );

        File output = new File(folder, fileName);

        ImageIO.write(image, "png", output);

        System.out.println("Captura guardada: " + fileName);
    }
}
