import java.util.PriorityQueue;
import java.util.Scanner;

public class Task7_Heap {

    
    static class ListNode {
        int data;
        ListNode next;

        ListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    
    public static ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;

        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
                (a, b) -> a.data - b.data
        );

        // Put the head node of each list into the heap (At most K elements)
        for (ListNode head : lists) {
            if (head != null) {
                minHeap.add(head);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        // Repeatedly extract the minimum node and push its next element
        while (!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();  
            tail.next = smallest;                
            tail = tail.next;

            if (smallest.next != null) {
                minHeap.add(smallest.next);
            }
        }

        return dummy.next;  
    }

    public static ListNode buildList(int[] values) {
        if (values.length == 0) return null;
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        return head;
    }

    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of sorted lists (K): ");
        int k = scanner.nextInt();

        ListNode[] lists = new ListNode[k];

        for (int i = 0; i < k; i++) {
            System.out.print("Enter number of elements in list " + (i + 1) + ": ");
            int n = scanner.nextInt();

            int[] values = new int[n];
            if (n > 0) {
                System.out.println("Enter " + n + " sorted integers:");
                for (int j = 0; j < n; j++) {
                    values[j] = scanner.nextInt();
                }
            }
            lists[i] = buildList(values);
        }

        System.out.println("\nInput lists:");
        for (int i = 0; i < k; i++) {
            System.out.print("  List " + (i + 1) + ": ");
            printList(lists[i]);
        }

        ListNode merged = mergeKLists(lists);

        System.out.print("\nMerged list: ");
        printList(merged);

        scanner.close();
    }
}
