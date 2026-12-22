package alex.circuits.ui;

import alex.circuits.io.FileHandler;
import alex.circuits.model.CircuitModel;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private final int WINDOW_WIDTH = 1200;
    private final int WINDOW_HEIGHT = 800;

    public MainWindow(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("CircuitSolver V1.0");
        setLocationRelativeTo(null);
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLayout(new FlowLayout(FlowLayout.LEFT));
    }

    public void createView(){
        CircuitCanvas circuitCanvas = new CircuitCanvas();
        add(circuitCanvas);
        pack();
    }

    public static void main(String[] args){
        CircuitModel circuit = new CircuitModel();
        FileHandler io = new FileHandler();

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.createView();

            window.setVisible(true);
        });
    }
}
