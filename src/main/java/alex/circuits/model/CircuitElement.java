package alex.circuits.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CircuitElement {
    private final String id;
    private final ArrayList<String> pins;
    private final ComponentType type;
    private String value;

    public enum ComponentType {
        R(1), C(2), L(3), V(4), I(5);

        final int id;
        ComponentType(int id){
            this.id = id;
        }
        public static ComponentType fromChar(char c){
            if(c == 'r' || c == 'R'){
                return R;
            } else if (c == 'c' || c == 'C'){
                return C;
            } else if (c == 'l' || c == 'L'){
                return L;
            } else if (c == 'v' || c == 'V'){
                return V;
            } else if (c == 'i' || c == 'I'){
                return I;
            }
        }
    }

    public CircuitElement(String id, ComponentType type, Collection<String> pins, String value){
        this.id = id;
        this.type = type;
        this.pins = new ArrayList<>(pins);
        this.value = value;
    }

    public String id(){
        return this.id;
    }
    public List<String> pins(){
        return List.copyOf(this.pins);
    }
    public String value(){
        return value;
    }
    public ComponentType type(){
        return type;
    }
}
