import java.util.Stack;
import java.util.Scanner;

public class Task3_Stack {

    
    public static int evaluatePostfix(String expression) {
        Stack<Integer> stack = new Stack<>();
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {

            if (token.equals("+") || token.equals("-") ||
                token.equals("*") || token.equals("/")) {

                int b = stack.pop();   
                int a = stack.pop();   

                int result;
                switch (token) {
                    case "+": result = a + b; break;
                    case "-": result = a - b; break;
                    case "*": result = a * b; break;
                    case "/": result = a / b; break;
                    default:  result = 0;     
                }
                stack.push(result);
            } else {

                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();  
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a postfix expression (tokens separated by spaces):");
        System.out.println("Example: 5 3 + 8 2 - *");
        String expression = scanner.nextLine();

        int result = evaluatePostfix(expression);
        System.out.println("Result: " + result);

        scanner.close();
    }
}
