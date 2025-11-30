import java.io.File;            // Necessary to represent the file
import java.io.FileNotFoundException; // To handle errors if file is missing
import java.util.ArrayList;     // The main topic!
import java.util.Scanner;       // To read the file

public class Main {

    public static void main(String[] args) {

        // 1. Create the ArrayList to hold our 'Budget Items'
        // We use <String> because we want to store the names of the items.
        ArrayList<String> budgetList = new ArrayList<>();

        try {
            // 2. Load the File
            // We create a File object pointing to our text file.
            File myFile = new File("resources/data.txt");

            // We hand the File object to the Scanner to read it.
            Scanner fileReader = new Scanner(myFile);

            // 3. Loop through the file line by line
            while (fileReader.hasNextLine()) {

                // Read the current line (e.g., "TV,600")
                String rawLine = fileReader.nextLine();

                // 4. Parse the data
                // We split the line at the comma.
                // "TV,600" becomes an array: parts[0] is "TV", parts[1] is "600"
                String[] parts = rawLine.split(",");

                String itemName = parts[0];

                // Convert the price string "600" into an integer 600
                int itemPrice = Integer.parseInt(parts[1]);

                // 5. The Logic (Filter)
                // If the item is cheap (less than 500), add it to our ArrayList
                if (itemPrice < 500) {
                    budgetList.add(itemName);
                }
            }

            // Close the scanner to save resources
            fileReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not find the file 'data.txt'");
            e.printStackTrace();
        }

        // 6. Display the Results
        System.out.println("--- Items under $500 ---");

        // Use a simple loop to print items inside the ArrayList
        for (String item : budgetList) {
            System.out.println(item);
        }

        // Optional: Show the total count using .size()
        System.out.println("Total items found: " + budgetList.size());
    }
}