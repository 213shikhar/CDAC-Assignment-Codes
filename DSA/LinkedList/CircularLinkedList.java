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
        next=null;
    }
}
public class CircularLinkedList {
    Node head;
    Node last;
    int count;

    CircularLinkedList(){
        head=last=null;
        count=0;
    }

    void create(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Elements:");
        for(int i=0; i<3; i++){
            Node newNode = new Node(sc.nextInt());
            if(head == null){
                head = newNode;
            }
            else{
                last.next=newNode;
            }
            last = newNode;
            last.next=head;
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
            System.out.println("\nYour List is: ");
            do{
                System.out.print(r.data);
                if(r.next!=head){
                    System.out.print("->");
                }
                r=r.next;
            }
            while(r!=head);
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
        }
        last.next = head;
        count++;
    }

    void insert(int value, int pos){
        // check conditions
        Node newNode = new Node(value);
        if(head == null || count<=1){
            System.out.println("Insert some nodes");
        }
        else{
            if(pos<1 && pos > count + 1){
                System.out.println("invalid position");
            }
            else{
                Node r = head;
                for(int i=1; i<pos-1 && r.next != head; i++){
                    r=r.next;
                }
                newNode.next=r.next;    // make connections then drop connections
                r.next = newNode;
            }
            count++;
        }
    }
    void insert(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = newNode;
        }
        else{
            last.next=newNode;
        }
        last = newNode;
        last.next=head;
        count++;
    }
    void delete(){
        if(head == null){
            System.out.println("List is empty");
        }
        else{
            if (head == last){
                head=last=null;
            }
            else{
                head = head.next;
                last.next = head;
            }
            count--;
        }
    }

    void delete(int pos){
        if(head == null){
            System.out.println("List is empty");
        }
        else{
            if (count<pos || count < 2){
                System.out.println("Enter valid position");
            }
            else{
                Node r = head;
                for(int i=1; i<pos-1; i++){
                    r = r.next;
                }
                r.next = r.next.next;
            }
            count--;
        }
    }

    void deleteLast(){
        if(head == null){
            System.out.println("List is empty");
        }
        else{
            if (head==last){
                head=last=null;
            }
            else{
                Node r = head;
                while(r.next!=last){
                    r=r.next;
                }
                r.next=head;
                last = r;
            }
            count--;
        }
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
        CircularLinkedList clo = new CircularLinkedList();
        clo.create();
        clo.display();
        clo.insert(555);
        clo.display();
        clo.insert(19, 4);
        clo.display();
        clo.insertBegin(100);
        clo.display();
        clo.delete(2);
        clo.display();
        clo.deleteLast();
        clo.display();
        clo.search(3);
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\LinkedList> java CircularLinkedList      
Enter Elements:
34 17 29 3 27

Your List is: 
34->17->29
Your List is: 
34->17->29->555
Your List is: 
34->17->29->19->555
Your List is: 
100->34->17->29->19->555
Your List is: 
100->17->29->19->555
Your List is:
100->17->29->19
not found */