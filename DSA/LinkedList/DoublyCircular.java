import java.util.Scanner;
class Node {
    Node prev;
    Node next;
    int data;

    Node(){
        prev=next;
        data = 0;
    }
    Node(int d){
        this.prev=this.next=null;
        this.data=d;
    }
}
public class DoublyCircular {
    Node head;
    Node last;
    int count;
    DoublyCircular(){
        head=last=null;
        count = 0;
    }
    void create(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter list elements");
        for(int i=0; i<5; i++){
            Node newNode = new Node(sc.nextInt());
            if(head == null){   // first node
                head = last = newNode;
                head.next = head.prev = head;
            }
            else{
                last.next = newNode;
                newNode.prev = last;
                newNode.next = head;
                head.prev = newNode;
                last = newNode;
            }
        }
        sc.close();
    }
    void display(){
        if(head == null){
            System.out.println("Empty List");
        }
        else{
            Node r = head;
            do{
                System.out.print(r.data);
                if(r.next!=head){
                    System.out.print("->");
                }
                r=r.next;
            }
            while(r!=head);
            System.out.println();
        }
    }
    void insertBegin(int value){
        Node newNode = new Node(value);
        if(head==null){
            head=last=newNode;
            newNode.next = newNode.prev = head;
        }
        else{
            newNode.next = head;
            head = newNode;
            newNode.prev = last;
            last.next = head;
        }
        count++;
    }
    void insert(int value){
        Node newNode = new Node(value);
        if(head==null){
            head=last=newNode;
            newNode.next = newNode.prev = head;
        }
        else{
            last.next = newNode;
            newNode.prev = last;
            last = newNode;
            last.next = head;
            head.prev = last;
        }
        count++;
    }
    void insert(int value, int pos){
        Node newNode = new Node(value);
        // creating one node if list empty
            if(head == null){
                head = newNode;
            }
            else{
                if(count>pos || count>2){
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

    void deleteBegin(){
        if(head==null){
            System.out.println("List is empty");
        }
        else{
            // if single node
            if(head == last){
                head=last=null;
            }
            else{
                head = head.next;
                head.prev = last;
                last.next = head;
            }
        }
        count--;
    }
    void deleteBetween(int pos){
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
    void deleteLast(){
        if(head==null){
            System.out.println("List is empty");
        }
        else{
            // if single node
            if(head == last){
                head=last=null;
            }
            else{
                last = last.prev;
                last.next = head;  
            }
        }
        count--;
    }
    void search(int key){
        if(head==null){
            System.out.println("Empty List");
        }
        else{
            Node r = head;
            while(r.next!=head){
                if(r.data == key){
                    System.out.println("\nElement found");
                    break;
                }
                r=r.next;
            }
            if(r.next == head){
                System.out.println("\nnot found");
            }
        }
    }
    public static void main(String[] args) {
        DoublyCircular dco = new DoublyCircular();
        dco.create();
        dco.display();
        dco.insertBegin(67);
        dco.display();
        dco.insert(100);
        dco.display();
        dco.insert(35, 3);
        dco.display();
        dco.deleteBegin();
        dco.display();
        dco.deleteLast();
        dco.display();
        dco.deleteBetween(2);
        dco.display();
        dco.search(3);
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\LinkedList> java DoublyCircular      
Enter list elements
45 13 91 28 3 
45->13->91->28->3
67->45->13->91->28->3
67->45->13->91->28->3->100
67->45->35->13->91->28->3->100
45->35->13->91->28->3->100
45->35->13->91->28->3
45->13->91->28->3 */