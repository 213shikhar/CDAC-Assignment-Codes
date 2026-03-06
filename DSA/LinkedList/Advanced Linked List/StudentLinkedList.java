import java.util.Scanner;
class Node{
    Student data;
    Node next;

    Node(){
        data = null;
        next = null;
    }
    Node(Student d){
        this.data = d;
        this.next = null;
    }
}
class Student{
    int roll;
    String sname;
    int marks;

    Student(int r, String n, int m){
        this.roll = r;
        this.sname = n;
        this.marks = m;
    }

    @Override
    public String toString() {
        return "RollNo: "+roll+" Name: "+sname+" Marks: "+marks;
    }
}
public class StudentLinkedList {
    Node head;
    int count;
    void create(int n){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter "+n+" records:");
        for(int i=0; i<n; i++){
            Node newNode = new Node(new Student(sc.nextInt(), sc.next(), sc.nextInt()));
            if(head == null){
                head = newNode;
            }
            else{
                Node r = head;
                while(r.next!=null){
                    r=r.next;
                }
                r.next = newNode;
                count++;
            }
        }
    }

    void display(){
        if (head == null){
            System.out.println("List is empty!");
        }
        else{
            Node r=head;
            while(r!=null){
                System.out.println(r.data);
                if(r.next!=null){
                    System.out.print("->");
                }
                r=r.next;
            }
        }
    }

    // insert last
    void insert(Student v){
        Node newNode = new Node(v);
        if(head == null){
            head = newNode;
        }
        else{
            Node r = head;
            while(r.next!=null){
                r=r.next;
            }
            r.next = newNode;
            count++;
        }
    }

    void delete(){
        if(head == null){
            System.out.println("List is already empty!");
        }
        else{
            if(head.next == null){
                head = null;
            }
            else{
                Node r = head;
                while(r.next.next!=null){
                    r=r.next;
                }
                r.next = null;
            }
            count--;
        }
    }
    void search(int rollKey){
        if(head == null){
            System.out.println("List is already empty!");
        }
        else{
            Node r = head;
            while(r!=null){
                if(r.data.roll == rollKey){
                    System.out.println("Student Record Found: " + r.data);
                    break;
                }
                r=r.next;
            }
            if(r.next == null){
                System.out.println("Student Record Not Found");
            }
        }
    }
    public static void main(String[] args) {
        StudentLinkedList slo = new StudentLinkedList();
        slo.create(3);
        slo.display();
        slo.insert(new Student(312, "Mira", 86));
        System.out.println("\nAdded New Student Record:");
        slo.display();
        System.out.println("\nDeleting last student record: ");
        slo.delete();
        slo.display();
        slo.search(211);
    }    
}
