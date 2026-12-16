package alex.circuits.model;

import org.jgrapht.Graph;
import org.jgrapht.graph.AsUnmodifiableGraph;
import org.jgrapht.graph.Pseudograph;

import java.util.*;

public class CircuitModel {
    private final Map<String, CircuitElement> componentList = new LinkedHashMap<>();
    private final Graph<String, String> circuitGraph = new Pseudograph<>(String.class);

    public CircuitModel(){}

    // basic operations ==========================================================
    public void addElement(CircuitElement el){
        String key = el.id();
        componentList.put(key, el);

        insertToGraph(el);
    }

    public void removeElement(CircuitElement el){
        componentList.remove(el.id());

        removeFromGraph(el);
    }

    // graph operations ==========================================================
    public void insertToGraph(CircuitElement el){
        if(el.pins().size() == 2){
            circuitGraph.addVertex(el.pins().getFirst());
            circuitGraph.addVertex(el.pins().getLast());

            circuitGraph.addEdge(el.pins().getFirst(), el.pins().getLast(), el.id());
        }
    }

    public void removeFromGraph(CircuitElement el){
        circuitGraph.removeEdge(el.id());

        for(String pin : el.pins()){
            if(circuitGraph.degreeOf(pin) == 0){
                circuitGraph.removeVertex(pin);
            }
        }
    }

    // basic queries ==================================================================
    public Graph<String, String> getGraph(){
        return new AsUnmodifiableGraph<>(circuitGraph);
    }

    public Optional<CircuitElement> findById(String id){
        return Optional.ofNullable(componentList.get(id));
    }

    public Collection<CircuitElement> allElements(){
        return Collections.unmodifiableCollection(componentList.values());
    }

    public boolean hasGround(){
        return circuitGraph.containsVertex("0");
    }

    public boolean isValid() {
        return hasGround();
    }
}
