import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Milestone 4: Safe file parsing with exceptions.
 * Each valid line has exactly three fields: item,quantity,supplier
 */
public class DeliveryParser {

    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "deliveries.txt";
        System.out.println("Reading file: " + fileName);
        System.out.println("-----------------------------------");

        int acceptedCount = 0;
        int totalQuantity = 0;
        List<String> rejected = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();

                // Skip blank lines and # comments
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }

                try {
                    int quantity = parseLine(trimmed, lineNumber);
                    acceptedCount++;
                    totalQuantity += quantity;
                    System.out.println("Line " + lineNumber + " accepted: " + trimmed);
                } catch (NumberFormatException e) {
                    rejected.add("Line " + lineNumber + ": quantity is not a valid number -> \"" + trimmed + "\"");
                } catch (InvalidQuantityException e) {
                    rejected.add("Line " + e.getLineNumber() + ": " + e.getMessage() + " -> \"" + trimmed + "\"");
                } catch (IllegalArgumentException e) {
                    rejected.add("Line " + lineNumber + ": " + e.getMessage() + " -> \"" + trimmed + "\"");
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Sorry, the file '" + fileName + "' could not be found. "
                    + "Please check the file name and location, then try again.");
            return;
        } catch (IOException e) {
            System.out.println("Sorry, something went wrong while reading '" + fileName + "'. "
                    + "Please try again.");
            return;
        }

        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Accepted lines : " + acceptedCount);
        System.out.println("Total quantity : " + totalQuantity);
        System.out.println("Rejected lines : " + rejected.size());
        for (String reason : rejected) {
            System.out.println("  - " + reason);
        }
    }

    /** Parses one data line and returns its quantity, or throws if the line is bad. */
    private static int parseLine(String line, int lineNumber) throws InvalidQuantityException {
        String[] parts = line.split(",");
        if (parts.length != 3) {
            throw new IllegalArgumentException(
                    "expected exactly 3 fields but found " + parts.length);
        }
        for (String part : parts) {
            if (part.trim().isEmpty()) {
                throw new IllegalArgumentException("a field is missing or empty");
            }
        }
        int quantity = Integer.parseInt(parts[1].trim()); // may throw NumberFormatException
        if (quantity <= 0) {
            throw new InvalidQuantityException(lineNumber, quantity);
        }
        return quantity;
    }
}
