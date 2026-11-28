
package slidecapture;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class SlideDetector {

    private BufferedImage referenceImage;
    private BufferedImage candidateImage;

    private int stableCount = 0;

    private static final int SAMPLE_STEP = 4;
    private static final int PIXEL_THRESHOLD = 45;

    private static final double CHANGE_THRESHOLD = 8.0;
    private static final double STABILITY_THRESHOLD = 2.0;

    private static final int REQUIRED_STABLE_CHECKS = 2;

    public boolean hasChanged(BufferedImage currentImage) {

        if (referenceImage == null) {
            referenceImage = copyImage(currentImage);
            return true;
        }

        double changePercentage =
                calculateDifference(referenceImage, currentImage);

        if (changePercentage < CHANGE_THRESHOLD) {
            candidateImage = null;
            stableCount = 0;
            return false;
        }

        if (candidateImage == null) {
            candidateImage = copyImage(currentImage);
            stableCount = 1;
            return false;
        }

        double stabilityPercentage =
                calculateDifference(candidateImage, currentImage);

        if (stabilityPercentage <= STABILITY_THRESHOLD) {
            stableCount++;
        } else {
            candidateImage = copyImage(currentImage);
            stableCount = 1;
        }

        if (stableCount >= REQUIRED_STABLE_CHECKS) {

            referenceImage = copyImage(currentImage);

            candidateImage = null;
            stableCount = 0;

            return true;
        }

        return false;
    }

    private double calculateDifference(
            BufferedImage image1,
            BufferedImage image2) {

        int width = image1.getWidth();
        int height = image1.getHeight();

        int differentPixels = 0;
        int totalPixels = 0;

        for (int y = 0; y < height; y += SAMPLE_STEP) {

            for (int x = 0; x < width; x += SAMPLE_STEP) {

                int rgb1 = image1.getRGB(x, y);
                int rgb2 = image2.getRGB(x, y);

                int red1 = (rgb1 >> 16) & 0xFF;
                int green1 = (rgb1 >> 8) & 0xFF;
                int blue1 = rgb1 & 0xFF;

                int red2 = (rgb2 >> 16) & 0xFF;
                int green2 = (rgb2 >> 8) & 0xFF;
                int blue2 = rgb2 & 0xFF;

                int difference =
                        Math.abs(red1 - red2)
                                + Math.abs(green1 - green2)
                                + Math.abs(blue1 - blue2);

                if (difference > PIXEL_THRESHOLD) {
                    differentPixels++;
                }

                totalPixels++;
            }
        }

        if (totalPixels == 0) {
            return 0;
        }

        return (double) differentPixels / totalPixels * 100;
    }

    private BufferedImage copyImage(BufferedImage original) {

        BufferedImage copy = new BufferedImage(
                original.getWidth(),
                original.getHeight(),
                BufferedImage.TYPE_INT_RGB
        );

        Graphics2D graphics = copy.createGraphics();

        graphics.drawImage(original, 0, 0, null);

        graphics.dispose();

        return copy;
    }
}

