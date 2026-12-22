package alex.circuits.layout;

import alex.circuits.model.CircuitElement;
import alex.circuits.model.CircuitModel;
import org.eclipse.elk.alg.layered.options.LayeredMetaDataProvider;
import org.eclipse.elk.alg.layered.options.LayeredOptions;
import org.eclipse.elk.core.RecursiveGraphLayoutEngine;
import org.eclipse.elk.core.data.LayoutMetaDataService;
import org.eclipse.elk.core.options.*;
import org.eclipse.elk.core.util.BasicProgressMonitor;
import org.eclipse.elk.graph.ElkEdge;
import org.eclipse.elk.graph.ElkNode;
import org.eclipse.elk.graph.ElkPort;
import org.eclipse.elk.graph.util.ElkGraphUtil;
import org.jgrapht.Graph;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GraphHandler {
    static {
        LayoutMetaDataService.getInstance()
                .registerLayoutMetaDataProviders(new LayeredMetaDataProvider());
    }

    public ElkNode getElkGraph(CircuitModel model){
        Graph<String, String> g = model.getGraph();
        ElkNode root = ElkGraphUtil.createGraph();

        root.setProperty(CoreOptions.ALGORITHM, LayeredOptions.ALGORITHM_ID);
        root.setProperty(CoreOptions.DIRECTION, Direction.RIGHT);
        root.setProperty(CoreOptions.EDGE_ROUTING, EdgeRouting.ORTHOGONAL);
        root.setProperty(CoreOptions.SPACING_NODE_NODE, 40.0);
        root.setProperty(LayeredOptions.SPACING_NODE_NODE_BETWEEN_LAYERS, 60.0);

        Map<String, List<ElkPort>> portMap = new LinkedHashMap<>();
        for(CircuitElement el : model.allElements()){
            ElkNode node = createNode(root, el);

            ElkPort pin0 = createPort(node, PortSide.WEST, 0, 15);
            ElkPort pin1 = createPort(node, PortSide.EAST, 60, 15);

            String net0 = el.pins().getFirst();
            String net1 = el.pins().getLast();

            portMap.computeIfAbsent(net0, (k) -> new ArrayList<>()).add(pin0);
            portMap.computeIfAbsent(net1, (k) -> new ArrayList<>()).add(pin1);
        }

        for(List<ElkPort> ports : portMap.values()){
            ElkEdge edge = ElkGraphUtil.createSimpleEdge(ports.getFirst(), ports.getLast());

        }

        new RecursiveGraphLayoutEngine().layout(root, new BasicProgressMonitor());
        return root;
    }

    private ElkPort createPort(ElkNode parent, PortSide side, double x, double y){
        ElkPort port = ElkGraphUtil.createPort(parent);
        port.setProperty(CoreOptions.PORT_SIDE, side);
        port.setLocation(x, y);
        return port;
    }

    private ElkNode createNode(ElkNode parent, CircuitElement el){
        ElkNode node = ElkGraphUtil.createNode(parent);
        node.setIdentifier(el.id());
        node.setDimensions(60, 30);
        node.setProperty(CoreOptions.PORT_CONSTRAINTS, PortConstraints.FIXED_POS);
        return node;
    }
}
