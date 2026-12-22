package alex.circuits.layout;

import alex.circuits.model.CircuitModel;
import org.eclipse.elk.alg.layered.options.LayeredMetaDataProvider;
import org.eclipse.elk.core.data.LayoutMetaDataService;
import org.eclipse.elk.graph.ElkNode;
import org.jgrapht.Graph;

public class GraphHandler {
    static {
        LayoutMetaDataService.getInstance()
                .registerLayoutMetaDataProviders(new LayeredMetaDataProvider());
    }

    private ElkNode graph;

    public void createGraph(CircuitModel model){
        Graph<String, String> g = model.getGraph();

    }
}
