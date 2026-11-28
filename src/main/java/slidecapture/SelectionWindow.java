
package slidecapture;

import javax.swing.*;
import java.awt.*;

public class SelectionWindow {

    public static Rectangle selectArea() {

        Rectangle screenBounds = new Rectangle(
                Toolkit.getDefaultToolkit().getScreenSize()
        );

        JWindow window = new JWindow();

        ScreenSelector selector = new ScreenSelector();

        window.setBounds(screenBounds);
        window.setBackground(new Color(0, 0, 0, 1));
        window.setAlwaysOnTop(true);
        window.add(selector);

        window.setVisible(true);

        // Esperar hasta que el usuario seleccione un área
        while (selector.getSelection() == null) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                window.dispose();
                return null;
            }
        }

        Rectangle selection = selector.getSelection();

        window.dispose();

        return selection;
    }
}
