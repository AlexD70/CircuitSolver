package alex.circuits.controllers;

import alex.circuits.layout.GraphHandler;
import alex.circuits.model.CircuitModel;
import alex.circuits.ui.CircuitCanvas;
import org.eclipse.elk.graph.ElkNode;

public class CircuitHandler {
    private CircuitModel model;
    private CircuitCanvas canvas;
    private GraphHandler handler;

    public CircuitHandler(CircuitModel model, CircuitCanvas canvas, GraphHandler handler) {
        this.model = model;
        this.canvas = canvas;
        this.handler = handler;
    }

}
