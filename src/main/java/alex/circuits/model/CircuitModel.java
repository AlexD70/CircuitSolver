package alex.circuits.model;

import org.jgrapht.Graph;
import org.jgrapht.graph.AsUnmodifiableGraph;
import org.jgrapht.graph.Pseudograph;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class CircuitModel {
    private final Map<String, CircuitElement> componentList = new LinkedHashMap<>();
    private final Graph<String, String> circuitGraph = new Pseudograph<>(String.class);
    private String title;

    private List<Runnable> listeners = new CopyOnWriteArrayList<>();

    public CircuitModel(){}

    // basic operations ==========================================================
    public void setTitle(String title){
        this.title = title;
    }

    public void addElement(CircuitElement el){
        String key = el.id();
        componentList.put(key, el);

        insertToGraph(el);
        notifyChanged();
    }

    private void addElementNoNotifyChanged(CircuitElement el){
        String key = el.id();
        componentList.put(key, el);

        insertToGraph(el);
    }

    public void setModel(List<CircuitElement> elements){
        emptyNoNotifyChanged();
        for(CircuitElement el : elements){
            addElementNoNotifyChanged(el);
        }

        notifyChanged();
    }

    public void removeElement(CircuitElement el){
        if(!componentList.containsValue(el)){
            return;
        }

        componentList.remove(el.id());

        removeFromGraph(el);
        notifyChanged();
    }

    private void removeElementNoNotifyChanged(CircuitElement el){
        componentList.remove(el.id());

        removeFromGraph(el);
    }

    public void empty(){
        for(CircuitElement el : componentList.values()){
            removeElementNoNotifyChanged(el);
        }
        notifyChanged();
    }

    private void emptyNoNotifyChanged(){
        for(CircuitElement el : componentList.values()){
            removeElementNoNotifyChanged(el);
        }
    }

    public void addListener(Runnable r){
        listeners.add(r);
    }

    public void removeListener(Runnable r){
        listeners.remove(r);
    }

    public void notifyChanged(){
        for(Runnable r : listeners){
            try{
                r.run();
            } catch (ConcurrentModificationException e){
                e.printStackTrace();
            }
        }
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

    public String getTitle(){
        return this.title;
    }

    // misc & debugging
    @Override
    public String toString() {
        return super.toString() + "\nGRAPH:\n" + getGraph().toString();
    }
}
