
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

// Custom Unchecked Exception
class InvalidTestDataException extends RuntimeException {
    public InvalidTestDataException(String message) {
        super(message);
    }
}

public class CoreJavaMasteryDemo {

    // Generic utility method with bounded wildcard
    public static <T> Set<T> findDuplicates(List<T> items) {
        Set<T> seen = new HashSet<>();
        Set<T> duplicates = new LinkedHashSet<>();
        for (T item : items) {
            if (!seen.add(item)) {
                duplicates.add(item);
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
        Path filePath = Path.of("users.csv");

        try {
            // Write sample file using Java NIO
            Files.write(filePath, List.of("admin@hcl.com", "qa@hcl.com", "admin@hcl.com"));

            // Read lines using NIO
            List<String> emails = Files.readAllLines(filePath);
            if (emails.isEmpty()) {
                throw new InvalidTestDataException("Test data file is empty!");
            }

            // Collections: Count occurrences using HashMap
            Map<String, Integer> frequencyMap = new HashMap<>();
            for (String email : emails) {
                frequencyMap.put(email, frequencyMap.getOrDefault(email, 0) + 1);
            }

            System.out.println("Frequency Map: " + frequencyMap);
            System.out.println("Duplicate Entries: " + findDuplicates(emails));

        } catch (IOException e) {
            System.err.println("File I/O Error: " + e.getMessage());
        }
    }
}