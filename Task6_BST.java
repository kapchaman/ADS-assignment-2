import java.util.Scanner;

public class Task6_BST {

    
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    
    public static Node insert(Node root, int value) {
        if (root == null) return new Node(value);

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }
        return root;
    }

    
    public static Node findLCA(Node root, int p, int q) {
        Node current = root;

        while (current != null) {
            if (p < current.data && q < current.data) {

                current = current.left;
            } else if (p > current.data && q > current.data) {

                current = current.right;
            } else {

                return current;
            }
        }
        return null;  
    }

    
    public static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = scanner.nextInt();

        System.out.println("Enter " + n + " integer values to insert into the BST:");
        Node root = null;
        for (int i = 0; i < n; i++) {
            root = insert(root, scanner.nextInt());
        }

        System.out.print("BST in-order traversal: ");
        inorder(root);
        System.out.println();

        System.out.print("Enter two node values to find their LCA: ");
        int p = scanner.nextInt();
        int q = scanner.nextInt();

        Node lca = findLCA(root, p, q);
        if (lca != null) {
            System.out.println("LCA of " + p + " and " + q + " is: " + lca.data);
        } else {
            System.out.println("LCA not found.");
        }

        scanner.close();
    }
}
