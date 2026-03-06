// Generic Singly List
class Node<T>{
    T data;
    Node <T> next;

    Node (){
        data = null;
        next = null;
    }
    Node (T d){
        this.data = d;
        next = null;
    }
}
public class GenericSingly<T> {
    Node<T> head;
    int count;
    
    void insertBegin(T value){
        Node<T> newNode = new Node<T>(value);
        if(head == null){
            head = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        count++;
    }

    void display(){
        if(head == null){
            System.out.println("List is empty");
        }
        else{
            Node<T> r = head;
            while(r!= null){
                System.out.print(r.data);
                if(r.next!=null){
                    System.out.print(" -> ");
                }
                r=r.next;
            }
        }
    }

    public static void main(String[] args) {
        GenericSingly<String> gso = new GenericSingly<>();
        gso.insertBegin("Shikhar");
        gso.insertBegin("Devika");
        gso.display();
        
        System.out.println();

        GenericSingly<Student> gso2 = new GenericSingly<>();
        gso2.insertBegin(new Student(213, "Shikhar", 97.9));
        gso2.insertBegin(new Student(212, "Devika", 98.9));
        gso2.display();
    }  
}