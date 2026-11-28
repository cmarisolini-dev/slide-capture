
package slidecapture;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       SLIDECAPTURE");
        System.out.println("================================");

        try {

            // 1. Seleccionar el área de presentación
            System.out.println("Selecciona el área de las diapositivas...");

            Rectangle selectedArea = SelectionWindow.selectArea();

            if (selectedArea == null || selectedArea.isEmpty()) {
                System.out.println("No se seleccionó ninguna área.");
                return;
            }

            // 2. Inicializar componentes
            Robot robot = new Robot();

            SlideDetector detector = new SlideDetector();

            ImageStorage storage = new ImageStorage();

            System.out.println("Área seleccionada: " + selectedArea);
            System.out.println("SlideCapture está funcionando.");
            System.out.println("Esperando cambios en las diapositivas...");

            // 3. Detectar cambios continuamente
            while (true) {

                BufferedImage currentImage =
                        robot.createScreenCapture(selectedArea);

                boolean changed = detector.hasChanged(currentImage);

                if (changed) {

                    storage.saveImage(currentImage);

                }

                // Esperar un segundo antes de comparar nuevamente
                Thread.sleep(1000);
            }

        } catch (Exception e) {

            System.out.println("Error en SlideCapture:");
            e.printStackTrace();

        }
    }
}

