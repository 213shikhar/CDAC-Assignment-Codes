import java.util.*;
public class MapExamples {
    public static void main(String[] args) {
        HashMap <Integer, String> hm = new HashMap<Integer, String>();
        hm.put(213, "Shikhar Sharma");
        hm.put(210, "Devika Sharma");
        hm.put(212, "Rahul Anand");
        hm.put(211, "Gaurav Dixit");
        System.out.println("HashMap:");
        System.out.println(hm);
        System.out.println();

        LinkedHashMap <Integer, String> lhm = new LinkedHashMap<Integer, String>();
        lhm.put(213, "Shikhar Sharma");
        lhm.put(210, "Devika Sharma");
        lhm.put(212, "Rahul Anand");
        lhm.put(211, "Gaurav Dixit");
        System.out.println("LinkedHashMap:");
        System.out.println(lhm);
        System.out.println();

        TreeMap <Integer, String> tm = new TreeMap<Integer, String>();
        tm.put(213, "Shikhar Sharma");
        tm.put(210, "Devika Sharma");
        tm.put(212, "Rahul Anand");
        tm.put(211, "Gaurav Dixit");
        System.out.println("TreeMap:");
        System.out.println(tm);
        System.out.println();

        // another way of printing tm
        System.out.println("Another way of printing TreeMap Data (Collection and tm.values())");
        Collection c = tm.values();
        Iterator ic = c.iterator();
        while(ic.hasNext()){
            System.out.println(ic.next());
        }
        System.out.println();

        // another way of printing tm
        System.out.println("Another way of printing TreeMap Data (m.entrySet()and Map.Entery))");
        Set s = tm.entrySet();
        Iterator iset = s.iterator();
        while(iset.hasNext()){
            System.out.println(iset.next());
        }
        // Map.Entry me = (Map.Entry)tm.next();
        System.out.println();
    }
}