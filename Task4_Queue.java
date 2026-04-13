import java.util.Stack;
import java.util.Scanner;

public class Task4_Queue {

    
    static class MyQueue {
        private Stack<Integer> mainStack;
        private Stack<Integer> tempStack;

        public MyQueue() {
            mainStack = new Stack<>();
            tempStack = new Stack<>();
        }

        
        public void enqueue(int value) {
            mainStack.push(value);
        }

        
        public int dequeue() {
            if (isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }

            
            while (!mainStack.isEmpty()) {
                tempStack.push(mainStack.pop());
            }

            
            int frontElement = tempStack.pop();

            
            while (!tempStack.isEmpty()) {
                mainStack.push(tempStack.pop());
            }

            return frontElement;
        }

        
        public int peek() {
            if (isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }

            
            while (!mainStack.isEmpty()) {
                tempStack.push(mainStack.pop());
            }

            int frontElement = tempStack.peek();

            
            while (!tempStack.isEmpty()) {
                mainStack.push(tempStack.pop());
            }

            return frontElement;
        }

        
        public boolean isEmpty() {
            return mainStack.isEmpty();
        }

        
        public int size() {
            return mainStack.size();
        }
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MyQueue queue = new MyQueue();

        System.out.println("Queue operations — enter commands:");
        System.out.println("  enqueue <value>  |  dequeue  |  peek  |  exit");

        while (true) {
            System.out.print("> ");
            String command = scanner.next();

            if (command.equalsIgnoreCase("enqueue")) {
                int value = scanner.nextInt();
                queue.enqueue(value);
                System.out.println("Enqueued: " + value);

            } else if (command.equalsIgnoreCase("dequeue")) {
                if (queue.isEmpty()) {
                    System.out.println("Queue is empty!");
                } else {
                    System.out.println("Dequeued: " + queue.dequeue());
                }

            } else if (command.equalsIgnoreCase("peek")) {
                if (queue.isEmpty()) {
                    System.out.println("Queue is empty!");
                } else {
                    System.out.println("Front element: " + queue.peek());
                }

            } else if (command.equalsIgnoreCase("exit")) {
                break;

            } else {
                System.out.println("Unknown command.");
            }
        }
        scanner.close();
    }
}
