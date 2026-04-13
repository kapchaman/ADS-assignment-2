import java.util.Scanner;

public class Task2_LinkedList {

    
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    
    public static Node reverse(Node head) {
        Node prev = null;       
        Node current = head;    
        Node next;              

        while (current != null) {
            next = current.next;     
            current.next = prev;     
            prev = current;          
            current = next;          
        }
        return prev;  
    }

    
    public static Node buildList(int[] values) {
        if (values.length == 0) return null;
        Node head = new Node(values[0]);
        Node current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = new Node(values[i]);
            current = current.next;
        }
        return head;
    }

    
    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        int[] values = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        Node head = buildList(values);

        System.out.print("Original list:  ");
        printList(head);

        head = reverse(head);

        System.out.print("Reversed list:  ");
        printList(head);

        scanner.close();
    }
}
