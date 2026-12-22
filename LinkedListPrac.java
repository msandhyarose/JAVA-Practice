import java.util.*;

public class LinkedListPrac {
    
    public static void main(String[] args) {
        
        LinkedList<String> list = new LinkedList<>();
        list.add("Alice");
        list.addFirst("Papu");
        list.addLast("Bob");
        list.add(0, "Charlie");
        String s = list.peekLast();
        System.out.println("Linked List: " + list);
        System.out.println("Last Element: " + s);
        for(int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        

        //Code for Palindrome
        int x = 1341;
        int num = x;
        int palindrome = 0;
        while(num > 0)
        {
            palindrome = (10 * palindrome) + num % 10;
            num = num/10;
            System.out.println("Palindrome: " + palindrome);
        }

        if(x == palindrome)
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not a Palindrome");
        }
    }
    
}

