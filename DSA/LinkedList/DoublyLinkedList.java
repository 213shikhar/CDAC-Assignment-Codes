import java.util.Scanner;

class Node {
    Node prev;
    Node next;
    int data;

    Node(){
        prev=next=null;
        data = 0;
    }
    Node(int d){
        this.prev=null;
        this.next=null;
        this.data=d;
    }
}

public class DoublyLinkedList {
    Node head;
    Node last;
    int count;
    DoublyLinkedList(){
        head=last=null;
        count = 0;
    }
    void create(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num of nodes:");
        int n = sc.nextInt();
        System.out.println("Enter elements:");
        for(int i=0; i<n; i++){
            Node newNode = new Node(sc.nextInt());
            // creating one node if list empty
            if(head == null){
                head = newNode;
            }
            else{
                last.next = newNode;
                newNode.prev = last;
            }
            last = newNode;
            count++;
        }
        sc.close();
    }
    void display(){
        if(head == null){
            System.out.println("List is empty");
        }
        else{
            Node r = head;
            System.out.println("\nYour List is:");
            while(r!=null){
                System.out.print(r.data);
                if(r.next != null){
                    System.out.print("->");
                }
                r = r.next;
            }
        }
    }
    void insertBegin(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = last = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
            head.prev = newNode;
        }
        count++;
    }
    // adding at last
    void insert(int value){
        Node newNode = new Node(value);
            // creating one node if list empty
            if(head == null){
                head = newNode;
            }
            else{
                last.next = newNode;
                newNode.prev = last;
            }
            last = newNode;
            count++;
    }
    void insert(int value, int pos){
        Node newNode = new Node(value);
        // creating one node if list empty
            if(head == null){
                head = newNode;
            }
            else{
                if(count<pos || count<2){
                    System.out.println("Enter valid position");
                }
                else{
                    Node r = head;
                    for(int i=1; i<pos-1; i++){
                        r = r.next;
                    }
                    newNode.prev = r;
                    newNode.next = r.next;
                    r.next = newNode;
                    r.next.prev = newNode;
                }
            }
            count++;
    }
    void delBegin(){
        if(head == null){
            System.out.println("empty list");
        }
        else{
            if(head ==last){
                head = last = null;
            }
            else{
                head = head.next;
                head.prev = null;
            }
        }
    }
    void delLast(){
        if(head == null){
            System.out.println("empty list");
        }
        else{
            if(head ==last){
                head = last = null;
            }
            else{
                last = last.prev;
                last.next = null;

            }
        }
    }
    void delBetween(int pos){
        if(head == null){
            System.out.println("empty list");
        }
        else{
            if(head ==last){
                head = last = null;
            }
            else{
                Node r = head;
                for(int i=1; i<pos-1; i++){
                    r=r.next;
                }
                r.next = r.next.next;
                r.next.prev = r;
            }
        }
        count--;
    }
    
    void search(int key){
        if(head == null){
            System.out.println("List is empty");
        }
        else{
            Node r = head;
            while(r!=null){
                if(r.data == key){
                    System.out.println("\nElement found");
                    break;
                }
                r=r.next;
            }
            if(r==null){
                System.out.println("\nElement not found");
            }
        }
    }
    void reverse(){ 
        // to be written
        }

    public static void main(String[] args) {
        DoublyLinkedList dlo = new DoublyLinkedList();
        dlo.create();
        dlo.display();
        dlo.insertBegin(67);
        dlo.display();
        dlo.insert(35, 3);
        dlo.display();
        dlo.insert(100);
        dlo.display();
        dlo.delBegin();
        dlo.display();
        dlo.delBetween(2);
        dlo.display();
        dlo.delLast();
        dlo.display();
        dlo.search(3);
    }    
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\LinkedList> java DoublyLinkedList      
enter num of nodes:
5
Enter elements:
23 18 49 3 24

Your List is:
23->18->49->3->24
Your List is:
67->23->18->49->3->24
Your List is:
67->23->35->18->49->3->24
Your List is:
67->23->35->18->49->3->24->100
Your List is:
23->35->18->49->3->24->100
Your List is:
23->18->49->3->24->100
Your List is:
23->18->49->3->24
Element found */