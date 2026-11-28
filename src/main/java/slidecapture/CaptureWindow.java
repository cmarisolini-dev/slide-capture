
package slidecapture;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.concurrent.*;

public class CaptureWindow extends JFrame {

    private Rectangle selectedArea;

    private final JLabel statusLabel;
    private final JLabel counterLabel;

    private final JButton selectButton;
    private final JButton startButton;
    private final JButton pauseButton;
    private final JButton stopButton;
    private final JButton minimizeButton;

    private final ScheduledExecutorService executor =
            Executors.newSingleThreadScheduledExecutor();

    private ScheduledFuture<?> captureTask;

    private Robot robot;
    private SlideDetector detector;
    private ImageStorage storage;

    private int captureCounter = 0;

    public CaptureWindow() {

        setTitle("SlideCapture");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(0, 1, 10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        // Título
        JLabel titleLabel = new JLabel(
                "SlideCapture",
                SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));

        // Estado
        statusLabel = new JLabel(
                "Estado: Esperando selección",
                SwingConstants.CENTER
        );

        counterLabel = new JLabel(
                "Diapositivas capturadas: 0",
                SwingConstants.CENTER
        );

        // Botones
        selectButton = new JButton("Seleccionar área");
        startButton = new JButton("Iniciar captura");
        pauseButton = new JButton("Pausar captura");
        stopButton = new JButton("Detener captura");
        minimizeButton = new JButton("Minimizar");

        startButton.setEnabled(false);
        pauseButton.setEnabled(false);
        stopButton.setEnabled(false);

        // Eventos
        selectButton.addActionListener(e -> selectArea());

        startButton.addActionListener(e -> startCapture());

        pauseButton.addActionListener(e -> pauseCapture());

        stopButton.addActionListener(e -> stopCapture());

        minimizeButton.addActionListener(e ->
                setState(JFrame.ICONIFIED)
        );

        // Agregar componentes
        mainPanel.add(titleLabel);
        mainPanel.add(statusLabel);
        mainPanel.add(counterLabel);
        mainPanel.add(selectButton);
        mainPanel.add(startButton);
        mainPanel.add(pauseButton);
        mainPanel.add(stopButton);
        mainPanel.add(minimizeButton);

        add(mainPanel);

        detector = new SlideDetector();
        storage = new ImageStorage();
    }

    // Seleccionar región de la pantalla
    private void selectArea() {

        selectButton.setEnabled(false);

        statusLabel.setText("Selecciona el área de presentación...");

        Thread selectionThread = new Thread(() -> {

            Rectangle area = SelectionWindow.selectArea();

            SwingUtilities.invokeLater(() -> {

                selectedArea = area;

                if (selectedArea != null && !selectedArea.isEmpty()) {

                    statusLabel.setText("Área seleccionada correctamente");

                    startButton.setEnabled(true);

                } else {

                    statusLabel.setText("Selección cancelada");

                    selectButton.setEnabled(true);
                }
            });

        });

        selectionThread.start();
    }

    // Iniciar captura automática
    private void startCapture() {

        try {

            if (selectedArea == null) {
                return;
            }

            robot = new Robot();

            if (captureTask != null && !captureTask.isDone()) {
                return;
            }

            statusLabel.setText("Capturando diapositivas...");

            selectButton.setEnabled(false);
            startButton.setEnabled(false);
            pauseButton.setEnabled(true);
            stopButton.setEnabled(true);

            captureTask = executor.scheduleAtFixedRate(() -> {

                try {

                    BufferedImage currentImage =
                            robot.createScreenCapture(selectedArea);

                    if (detector.hasChanged(currentImage)) {

                        storage.saveImage(currentImage);

                        captureCounter++;

                        SwingUtilities.invokeLater(() ->
                                counterLabel.setText(
                                        "Diapositivas capturadas: " + captureCounter
                                )
                        );
                    }

                } catch (Exception ex) {

                    SwingUtilities.invokeLater(() -> {
                        statusLabel.setText("Error durante la captura");
                        pauseCapture();
                    });

                    ex.printStackTrace();
                }

            }, 0, 1, TimeUnit.SECONDS);

        } catch (AWTException ex) {

            statusLabel.setText("No se pudo iniciar la captura");

            ex.printStackTrace();
        }
    }

    // Pausar captura
    private void pauseCapture() {

        if (captureTask != null) {

            captureTask.cancel(false);
            captureTask = null;
        }

        statusLabel.setText("Captura pausada");

        startButton.setEnabled(true);
        pauseButton.setEnabled(false);
        stopButton.setEnabled(true);
    }

    // Detener captura
    private void stopCapture() {

        if (captureTask != null) {

            captureTask.cancel(false);
            captureTask = null;
        }

        statusLabel.setText("Captura detenida");

        selectButton.setEnabled(true);
        startButton.setEnabled(selectedArea != null);
        pauseButton.setEnabled(false);
        stopButton.setEnabled(false);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CaptureWindow window = new CaptureWindow();

            window.setVisible(true);
        });
    }
}
