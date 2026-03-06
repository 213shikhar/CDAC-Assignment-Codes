import java.util.*;
public class CollectionsSortedEg {
    public static void main(String[] args) {
        ArrayList <String> al = new ArrayList<>();
        System.out.println("\nARRAY lIST");
        al.add("Shikhar");
        al.add("Shinchan");
        al.add("Himawari");
        al.add("Doraemon");
        al.add("Nobita");
        System.out.println("\nUnsorted List: "+al);
        
        Collections.sort(al);
        System.out.println("\nSorted List: "+al);
        
        Collections.reverse(al);
        System.out.println("\nReversed Sorted List: "+ al);
        
        System.out.println("\nLINKED LIST");
        LinkedList<Integer> l = new LinkedList<>();
        l.add(7);
        l.add(2);
        l.add(5);
        l.add(8);
        l.add(3);
        System.out.println("\nUnsorted List: " + l);

        Collections.sort(l);
        System.out.println("\nSorted List: " + l);

        l.sort(Comparator.reverseOrder());
        System.out.println("\nReversed Order List(with Comparator.reverseOrder()): " + l);
    }
}