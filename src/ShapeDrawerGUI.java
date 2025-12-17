import javax.swing.*;
import java.awt.*;

public class ShapeDrawerGUI extends JFrame {

    private Drawable[] shapesToDraw;

    public ShapeDrawerGUI(Drawable[] shapes) {
        this.shapesToDraw = shapes;

        setTitle("Project Shapes Drawer");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new MyDrawingPanel());

        setVisible(true);
    }

    private class MyDrawingPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            int x = 50;
            int y = 100;

            if (shapesToDraw == null) return;

            for (Drawable d : shapesToDraw) {
                if (d == null) continue;

                if (d instanceof Circle) {
                    Circle c = (Circle) d;
                    int radius = (int) c.getRadius();

                    g.setColor(Color.RED);
                    g.fillOval(x, y, radius * 2, radius * 2);

                    g.setColor(Color.BLACK);
                    g.drawString("Circle", x, y + (radius * 2) + 15);

                    x += (radius * 2) + 50;

                } else if (d instanceof Cube) {
                    Cube c = (Cube) d;
                    int side = (int) c.getSide();

                    g.setColor(Color.BLUE);
                    g.fillRect(x, y, side, side);

                    g.setColor(Color.BLACK);
                    g.drawString("Cube", x, y + side + 15);

                    x += side + 50;
                }
            }
        }
    }
}