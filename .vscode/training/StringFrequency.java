import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StringFrequency {
    public static void main(String[] args) {
        // Fix for the "Convert to try-with-resources" hint
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a string:");
            String input = sc.nextLine();
            
            // Fix for the "cannot find symbol: HashMap" error
            Map<Character, Integer> frequencyMap = new HashMap<>();

            // Logic to calculate frequency
            for (char c : input.toCharArray()) {
                if (c != ' ') { // Ignore spaces
                    frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
                }
            }

            // Display results
            System.out.println("Character Frequencies:");
            for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        } // Scanner 'sc' automatically closes here
    }
}