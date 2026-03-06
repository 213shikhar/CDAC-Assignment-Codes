class Node{
    int data;
    Node next;
    Node(){
        data=0;
        next=null;
    }
    Node(int d){
        this.data = d;
        this.next = null;
    }
}

public class SortedSingly {
    Node head;

    void sortedInsertion(int value){
        Node newNode = new Node(value);
        if(head == null){   //empty list condition
            head = newNode;
        }
        else if(head.data > value){  // inserting at first position
            newNode.next = head;
            head = newNode;
        }
        else{   // for both insertion at last and at position
            Node r = head;
            while(r.next != null && r.next.data < value){
                r = r.next;
            }
            if(r.next == null){   // going to last
                r.next = newNode;
            }
            else{ // in between
                newNode.next = r.next;
                r.next = newNode;
            }
        }
    }

    void showList(){
        if(head==null){
            System.out.println("List is empty");
        }
        else{
            Node r = head;
            while(r!=null){
                System.out.print(r.data);
                if(r.next!=null){
                    System.out.print("->");
                }
                r=r.next;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        SortedSingly sl = new SortedSingly();
        sl.sortedInsertion(45);
        sl.sortedInsertion(19);
        sl.sortedInsertion(49);
        sl.sortedInsertion(38);
        sl.showList();
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\LinkedList> java SortedSingly      
19->38->45->49 */