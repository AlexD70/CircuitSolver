package alex.circuits.io;

import alex.circuits.model.CircuitElement;
import alex.circuits.model.CircuitModel;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileHandler {
    private final SpiceReader spiceReader;

    public FileHandler(){
        spiceReader = new SpiceReader();
    }

    public void readFileToModel(File input, CircuitModel model) throws IOException {
        Scanner inputSc = new Scanner(input);

        // read title
        String title = inputSc.nextLine();

        // read elements
        ArrayList<CircuitElement> circuitElements = new ArrayList<>();

        while(inputSc.hasNextLine()){
            String line = inputSc.nextLine();
            circuitElements.add(spiceReader.lineToElement(line));
        }

        // update model
        model.setTitle(title);
        model.setModel(circuitElements);
    }
}
