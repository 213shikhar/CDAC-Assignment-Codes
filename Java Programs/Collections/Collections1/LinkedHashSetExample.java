import java.util.LinkedHashSet;
public class LinkedHashSetExample {
    public static void main(String[] args) {
        LinkedHashSet <Integer> l = new LinkedHashSet<Integer>();
        // add
        l.add(15);
        l.add(14);
        l.add(10);
        l.add(16);
        l.add(25);
        l.addFirst(19);
        l.addLast(37);
        System.out.println("Your Linked List: " + l);
        System.out.println("Size of linked list: " + l.size());
        // remove
        l.remove(3);
        l.removeFirst();
        l.removeLast();
        System.out.println("Your Linked List (after removal): " + l);
    }
}
