import java.util.*;
public class VectorExample {
    public static void main(String[] args) {
        Vector <String> v = new Vector<String>();
        v.add("Shikhar");
        v.add("Adam");
        v.add("Kritika");
        System.out.println("Capacity of vector (default): "+v.capacity());
        System.out.println("Your Vector: " + v);
        System.out.println("Hash code of vector: "+v.hashCode());
        System.out.println("Value at index 1: " + v.get(1));
        System.out.println("Size of vector: "+v.size());
        System.out.println("Capacity of vector: "+v.capacity());
        v.add(null);
        System.out.println("Your Vector (with null): " + v);
        System.out.println("Index of null: " + v.indexOf(null));
        v.insertElementAt("Devika", 1);
        System.out.println("Your Vector (after inserting at index): " + v);
        v.remove("Adam");
        System.out.println("Your Vector (after removing (Adam)): " + v);
    }
}
/*PS C:\Users\HP\Desktop\cdac java\Collections> java VectorExample      
Capacity of vector (default): 10
Your Vector: [Shikhar, Adam, Kritika]
Hash code of vector: 5473343
Value at index 1: Adam
Size of vector: 3
Capacity of vector: 10
Your Vector (with null): [Shikhar, Adam, Kritika, null]
Index of null: 3
Your Vector (after inserting at index): [Shikhar, Devika, Adam, Kritika, null]
Your Vector (after removing (Adam)): [Shikhar, Devika, Kritika, null] */
