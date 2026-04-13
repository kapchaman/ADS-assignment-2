
import java.util.ArrayList;
import java.util.Scanner;

public class Task1_ArrayList {

    public static int findMissingNumber(ArrayList<Integer> list) {
        int n = list.size();

        for (int i = 1; i <= n + 1; i++) {
            if (!list.contains(i)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter N (array size): ");
        int n = scanner.nextInt();

        System.out.println("Enter " + n + " distinct numbers from 1 to " + (n + 1) + ":");
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(scanner.nextInt());
        }

        int missing = findMissingNumber(list);
        System.out.println("Missing number: " + missing);

        scanner.close();
    }
}
