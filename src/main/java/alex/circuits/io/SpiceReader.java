package alex.circuits.io;

import alex.circuits.model.CircuitElement;

import javax.swing.text.html.Option;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class SpiceReader {
    public SpiceReader(){}

    public Optional<CircuitElement> handleLine(String line) throws IOException {
        return Optional.empty();
    }

    public CircuitElement lineToElement(String line) throws IOException {
        line = line.toLowerCase();

        String[] tokens = line.trim().split("\\s+");
        List<String> tokenList = Arrays.stream(tokens).filter((s) -> !s.isEmpty()).toList();

        if(tokenList.size() != 4){
            throw new IOException("Cannot turn line to circuit element: %s".formatted(line));
        }

        CircuitElement.ComponentType t = CircuitElement.ComponentType.fromChar(tokenList.getFirst().charAt(0));
        List<String> pins = tokenList.subList(1, tokenList.size() - 1);
        return new CircuitElement(tokenList.getFirst(), t, pins, tokenList.getLast());
    }
}
