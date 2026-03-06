import java.util.*;
public class StackExample {
    public static void main(String[] args) {
        Stack <Integer> s = new Stack<Integer>();
        s.push(34);
        s.push(62);
        s.push(23);
        s.push(65);
        s.push(14);
        s.push(10);
        s.push(37);

        System.out.println("Your Stack: "+s);
        //peek
        System.out.println(s.peek());
        //pop
        System.out.println("Removed top element: "+s.pop());
        System.out.println("Your Stack (After Removing): "+s);

        // checking for clear() - removes all the elements from any collections collections
        s.clear();
        System.out.println("your stack: "+s);
    }
}