package slidecapture;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Rectangle2D;

public class ScreenSelector extends JComponent {

    private Point startPoint;
    private Point endPoint;
    private Rectangle selection;

    public ScreenSelector() {

        setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));

        addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {
                startPoint = e.getPoint();
                endPoint = startPoint;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                endPoint = e.getPoint();

                selection = createRectangle(startPoint, endPoint);

                Window window = SwingUtilities.getWindowAncestor(ScreenSelector.this);
                if (window != null) {
                    window.dispose();
                }
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {

            @Override
            public void mouseDragged(MouseEvent e) {
                endPoint = e.getPoint();
                repaint();
            }
        });
    }

    private Rectangle createRectangle(Point start, Point end) {

        int x = Math.min(start.x, end.x);
        int y = Math.min(start.y, end.y);

        int width = Math.abs(start.x - end.x);
        int height = Math.abs(start.y - end.y);

        return new Rectangle(x, y, width, height);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setColor(new Color(0, 0, 0, 100));
        g2.fillRect(0, 0, getWidth(), getHeight());

        if (startPoint != null && endPoint != null) {

            Rectangle rect = createRectangle(startPoint, endPoint);

            g2.setColor(new Color(80, 180, 255, 60));
            g2.fill(rect);

            g2.setColor(Color.CYAN);
            g2.setStroke(new BasicStroke(2));
            g2.draw(rect);
        }

        g2.dispose();
    }

    public Rectangle getSelection() {
        return selection;
    }
}
