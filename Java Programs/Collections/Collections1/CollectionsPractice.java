import java.util.*;
public class CollectionsPractice {
    public static void main(String[] args) {
        int[] arr = new int[5];
        for(int i =5; i>0; i--){
            arr[5-i] = i;
        }
        // ArrayList <Integer> al = new ArrayList<>();
        // al.add(23);
        // al.add(12);
        // al.add(45);
        // al.add(15);
        // al.add(65);
        // System.out.println("Your ArrayList: "+al);
        Arrays.fill(arr,1,4,213);   // Arrays.fill(yourArr, fromIndex, toIndex, val) | 1 se 4 tak 213 daal do
        for(int i=0; i<5; i++){
            System.out.println(arr[i]);
        }
        System.out.println();

        BitSet bs = new BitSet(5);
        for(int i=0; i<5; i++){
            bs.set(i);
        }
        bs.clear(2);
        System.out.println(bs);

        // reversing a linked list
        LinkedList<Integer> l = new LinkedList<Integer>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);

        //iterator
        ListIterator <Integer> li = l.listIterator();
        System.out.println("LinkedList in original order:");
        while(li.hasNext()){
            System.out.print(li.next()+ " ");
        }
        System.out.println();
        System.out.println("LinkedList in reverse order:");
        while(li.hasPrevious()){
            System.out.print(li.previous()+" ");
        }
    }
}