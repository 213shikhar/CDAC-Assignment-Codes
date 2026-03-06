// Java Collections Framework Examples
// Set
import java.util.HashSet;
public class HashSetExample {
    public static void main(String[] args) {
        // creating object of HashSet
        HashSet <Integer> h = new HashSet<Integer>();

        // add
        h.add(32);
        h.add(43);
        h.add(12);
        h.add(28);
        h.add(22);
        // no indexing in HashSet()

        // display
        System.out.println("\nYour Hash Set: " + h);
        
        // size
        System.out.println("Size of hash set: " + h.size());
        System.out.println();

        // remove
        System.out.println("Removing a value.....");
        h.remove(22);
        System.out.println("Your Hash Set: " + h);

        // 

    }
}
