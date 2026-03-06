import java.util.*;
public class QueuesExample {
    public static void main(String[] args) {
        Queue<Integer> ql = new LinkedList<Integer>();
        ql.offer(23);
        ql.offer(21);
        ql.offer(28);
        ql.offer(22);
        System.out.println("Queue with LinkedList:");
        System.out.println(ql);
        System.out.println();
        
        Queue <String> qp = new PriorityQueue<String>();
        qp.offer("Shikhar");
        qp.offer("Devika");
        qp.offer("Ashutosh");
        qp.offer("Zoey");
        System.out.println("Queue with PriorityQueue:");
        System.out.println(qp);
        System.out.println();

        System.out.println("Viewing top elements:");
        // viewing top elements
        System.out.println(ql.peek());
        System.out.println(qp.peek());
        System.out.println();

        System.out.println("Deleted elements:");
        // deleting top elements
        System.out.println(ql.poll());
        System.out.println(qp.poll());
        System.out.println();

        System.out.println("Queue After pop operations:");
        System.out.println(ql);
        System.out.println(qp);
    }
}