import java.util.*;
public class QueueExample {
    public static void main(String[] args) {
        // Queue is an interface, use classes that implements that interface
        Queue <Integer> q = new LinkedList<Integer>();
        System.out.println("Your Queue (linked list): ");
        q.add(3);
        q.add(4);
        q.add(1);
        q.add(7);
        q.add(6);
        q.add(9);
        q.add(null);
        System.out.println(q);
        q.poll();
        System.out.println(q);
        q.remove();
        System.out.println(q);
        System.out.println("Size of queue: "+q.size());
        System.out.println("---------------------------------------");
        Queue <Integer> pq = new PriorityQueue<Integer>();
        System.out.println("Your Queue (linked list): ");
        pq.add(3);
        pq.add(4);
        pq.add(1);
        pq.add(7);
        pq.add(6);
        pq.add(9);
        pq.add(null);
        System.out.println(pq);
        pq.poll();
        System.out.println(pq);
        pq.remove();
        System.out.println(pq);
        System.out.println("Size of queue: "+q.size());
    }   
}