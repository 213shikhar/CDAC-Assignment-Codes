import java.util.Scanner;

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

public class LinkedList1{
    int count;
    Node head;
    Node last;

    LinkedList1(){
        count=0;
        head=null;
        last=null;
    }

    void create(){
        Scanner sc = new Scanner(System.in);
        Node r=null;
        System.out.println("Enter 5 Values:");
        for(int i=1; i<=5; i++){
            Node newNode=new Node(sc.nextInt());
            if(head==null){
                head=newNode;
                r=head;
                last = head;
            }
            else{
                r.next = newNode;
                r=newNode;
                last = last.next;
            }
            count++;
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

    void insertNode(int value){
        Node newNode = new Node(value);
        if (head==null){
            System.out.println("list is empty");
        }
        else{
            Node r = head;
            while(r.next!=null){
                r=r.next;
            }
            r.next = newNode;
        }
        count++;
    }
    
    void insertNode(int value, int pos){
        // check conditions
        Node newNode = new Node(value);
        if(head == null || count<=1){
            System.out.println("Insert some nodes");
        }
        else{
            if(count<=pos){
                System.out.println("enter valid position");
            }
            else{
                Node r = head;
                for(int i=1; i<pos-1; i++){
                    r=r.next;
                }
                newNode.next=r.next;    // make connections then drop connections
                r.next = newNode;
            }
        }
        count++;
    }
    
    void insertBegin(int value){
        Node newNode = new Node(value);
        if(head==null){
            head = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        count++;
    }
    
    void deleteNode(){
        if(head == null){
            System.out.println("List is empty");
        }
        else{
            head = head.next; // Just move the head to next
            count--;
        }
    }

    void deleteNode(int pos){
        if (head == null || count <= 1){
            System.out.println("enter some more nodes");
        }
        else if(pos <= 0 || pos > count){
            System.out.println("Invalid position");
        }
        else if(pos == 1){
            head = head.next; // delete head
            count--;
        }
        else{
            Node r = head;
            for(int i = 1; i < pos - 1; i++){
                r = r.next;
            }
            r.next = r.next.next;
            count--;
        }
    }


    void deleteLast(){
        if(head == null){
            System.out.println("List is empty");
        }
        else if(head.next == null){
            head = null;
        }
        else{
            Node r = head;
            while(r.next.next != null){
                r = r.next;
            }
            r.next = null; // remove last node
        }
        count--;
    }
    
    void reverse(){
        Node prev = null;
        Node current = null;
        Node temp = head;
        while(temp!=null){
            prev = current;
            current = temp;
            temp = temp.next;
            current.next = prev;
        }
        head = current;
    }

    static void concatenateList(LinkedList1 l1, LinkedList1 l2){
        if(l1.head == null && l2.head==null){
            System.out.println("List is empty");
        }
        else{
            l1.last.next = l2.head;
        }

    }
 
    public static void main(String[] args){
        LinkedList1 l = new LinkedList1();
        LinkedList1 l1 = new LinkedList1();
        LinkedList1 l2 = new LinkedList1();

        l.create();
        l.showList();
        l.insertBegin(100);
        l.showList();
        l.insertNode(111); // at last
        l.showList();
        l.insertNode(555, 3); // at position
        l.showList();
        l.deleteNode(); // from begining
        l.showList();
        l.deleteNode(2); // at position
        l.showList();
        l.deleteLast();
        l.showList();
        System.out.println("Reversing....");
        l.reverse();
        l.showList();
        
        System.out.println("\nCONCATINATION");
        // CONCATINATING PART
        System.out.println("Create L1");
        l1.create();
        System.out.println("\nCreate L2");
        l2.create();
        System.out.println("Displaying List 1");
        l1.showList();
        System.out.println("Displaying List 2");
        l2.showList();
        System.out.println("Concatenating.....");
        LinkedList1.concatenateList(l1, l2);
        l1.showList();
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\LinkedList> java LinkedList1      
Enter 5 Values:
4 1 9 3 2
4->1->9->3->2
100->4->1->9->3->2
100->4->1->9->3->2->111
100->4->555->1->9->3->2->111
4->555->1->9->3->2->111
4->1->9->3->2->111
4->1->9->3->2
Reversing....
2->3->9->1->4

CONCATINATION
Create L1
Enter 5 Values:
5 1 9 0 2

Create L2
Enter 5 Values:
4 1 3 9 6
Displaying List 1
5->1->9->0->2
Displaying List 2
4->1->3->9->6
Concatenating.....
5->1->9->0->2->4->1->3->9->6 */