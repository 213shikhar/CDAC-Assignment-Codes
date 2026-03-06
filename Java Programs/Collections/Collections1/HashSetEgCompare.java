import java.util.*;
public class HashSetEgCompare {
    public static void main(String args[]){
        HashSet<Integer> h1 = new HashSet <Integer> ();
        h1.add(23);
        h1.add(13);
        h1.add(46);
        h1.add(92);
        
        HashSet<Integer> h2 = new HashSet <Integer> ();
        h2.add(23);
        h2.add(43);
        h2.add(46);
        h2.add(92);

        if(h1.equals(h2)){
            System.out.println("Equal");
        }
        else{
            System.out.println("Not Equal");
        }
    }
}
