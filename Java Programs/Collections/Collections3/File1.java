/*Create a class named Item that represents an object you want to store in the priority queue. For this lab, we'll define an item with a name and a priority level.  
Create a main class, PriorityQueueLab, to instantiate the PriorityQueue and add Item objects.
Instead of having the Item class implement Comparable, you can define a separate Comparator to change the sorting logic without modifying Item.java.
*/
import java.util.*;
class Item{
    private String item_name;
    private int priority;
    Item(String name, int priority){
        this.item_name=name;
        this.priority=priority;
    }
    String getName(){
        return item_name;
    }
    int getPriority(){
        return priority;
    }
    @Override public String toString(){
        return item_name+" "+priority;
    }
}
public class File1 {
    public static void main(String[] args) {
        // comparator using arrow function
        Comparator<Item> pc = (i1, i2) -> Integer.compare(i1.getPriority(), i2.getPriority());
        Queue <Item> q = new PriorityQueue<Item>(pc);
        q.add(new Item("item_1", 3));
        q.add(new Item("item_2", 1));
        q.add(new Item("item_3", 2));
        q.add(new Item("item_4", 4));

        // elements in priority order
        while(!q.isEmpty()){
            System.out.println(q.poll());
        }
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Practice> java File1
item_2 1
item_3 2
item_1 3
item_4 4 */