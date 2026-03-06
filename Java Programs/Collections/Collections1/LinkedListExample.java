import java.util.*;
public class LinkedListExample {
    public static void main(String args[]){
        LinkedList<Integer> l1 = new LinkedList <Integer> ();
        l1.add(23);
        l1.add(13);
        l1.add(46);
        l1.add(92);
        
        LinkedList<Integer> l2 = new LinkedList <Integer> ();
        l2.add(23);
        l2.add(43);
        l2.add(46);
        l2.add(92);

        if(l1.equals(l2)){
            System.out.println("Equal");
        }
        else{
            System.out.println("Not Equal");
        }
    }
}
