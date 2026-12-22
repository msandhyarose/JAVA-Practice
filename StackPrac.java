import java.util.Stack;

public class StackPrac {
    
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
                stack.setSize(5);
        stack.push("Alice");
        stack.push("Bob");
        stack.push("Charlie");
        System.out.println(stack.pop());
        System.out.println( stack);
        stack.push("Sandhya");
        System.out.println(stack.size());
        
        
    }
}
