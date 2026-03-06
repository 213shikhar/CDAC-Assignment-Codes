import java.util.TreeSet;
public class TreeSetExample {
    public static void main(String[] args) {
        TreeSet <String> t = new TreeSet <String> ();
    
        // add
        t.add("Black");
        t.add("White");
        t.add("Yellow");
        t.add("Red");
        t.add("blue");
        
        System.out.println("Your tree set: " + t);
    } 
}
/*PS C:\Users\HP\Desktop\cdac java\Collections> java TreeSetExample
Your tree set: [Black, Red, White, Yellow, blue] */