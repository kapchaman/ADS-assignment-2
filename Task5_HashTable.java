import java.util.HashMap;
import java.util.Scanner;

public class Task5_HashTable {

    
    public static int firstNonRepeatingChar(String s) {

        HashMap<Character, Integer> frequency = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }

        
        for (int i = 0; i < s.length(); i++) {
            if (frequency.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;  
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        int index = firstNonRepeatingChar(input);

        if (index == -1) {
            System.out.println("No non-repeating character found.");
        } else {
            System.out.println("First non-repeating character: '" +
                    input.charAt(index) + "' at index " + index);
        }

        scanner.close();
    }
}
