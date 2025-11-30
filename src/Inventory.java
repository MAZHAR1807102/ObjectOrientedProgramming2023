import java.io.File;
import java.io.FileWriter; // Used to write to files
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections; // Used for sorting
import java.util.Scanner;

public class Inventory {
    public static void main(String[] args) {

        // 1. Create the ArrayList
        ArrayList<String> gadgetList = new ArrayList<>();

        // --- STEP 1: READ FROM FILE ---
        System.out.println("Reading file...");
        try {
            File inputFile = new File("resources/input_data.txt");
            Scanner reader = new Scanner(inputFile);

            while (reader.hasNextLine()) {
                String item = reader.nextLine();
                // Add every item from file to the ArrayList
                gadgetList.add(item);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file.");
            e.printStackTrace();
        }

        // --- STEP 2: ARRAYLIST OPERATIONS ---
        System.out.println("Processing data...");

        // Operation A: Search and Update (set)
        // We want to find "Mause" and fix the spelling to "Mouse"
        int typoIndex = gadgetList.indexOf("Mause"); // Finds the position (index)
        if (typoIndex != -1) {
            // .set(index, newValue) replaces the item at that spot
            gadgetList.set(typoIndex, "Mouse");
            System.out.println("Fixed typo: Mause -> Mouse");
        }

        // Operation B: Remove specific item (remove)
        // We want to throw away "Broken Screen"
        if (gadgetList.contains("Broken Screen")) {
            gadgetList.remove("Broken Screen");
            System.out.println("Removed: Broken Screen");
        }

        // Operation C: Sorting
        // This sorts the list alphabetically (A-Z)
        Collections.sort(gadgetList);
        System.out.println("List sorted alphabetically.");


        // --- STEP 3: WRITE TO NEW FILE ---
        System.out.println("Writing to output file...");

        try {
            // FileWriter creates a new file.
            File outputFile = new File("resources/cleaned_inventory.txt");
            FileWriter writer = new FileWriter(outputFile);

            // Loop through our clean ArrayList and write each item
            for (String gadget : gadgetList) {
                writer.write(gadget + "\n"); // "\n" adds a new line
            }

            // CRITICAL: Always close the writer, or the file might be empty!
            writer.close();
            System.out.println("Success! Check 'cleaned_inventory.txt' for results.");

        } catch (IOException e) {
            System.out.println("Error writing file.");
            e.printStackTrace();
        }
    }
}
