package alex.circuits.ui;

import javax.swing.*;
import java.awt.*;

public class CircuitCanvas extends JPanel {
    public CircuitCanvas() {
        setPreferredSize(new Dimension(800, 800));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
    }
}
