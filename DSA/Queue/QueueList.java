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
public class QueueList {
    Node front;
    Node rear;
    QueueList(){
        front = rear = null;
    }
    boolean isEmpty(){
        if(front == null){
            return true;
        }
        else{
            return false;
        }
    }
    
    void enqueue(int value){
        Node newNode = null;
        newNode = new Node(value);
        // // overflow
        // if(newNode == null){
        //     System.out.println("Overflow!");
        // }
        
        if(isEmpty()){
            front = rear = newNode;
        }
        rear.next = newNode;
        rear = newNode;
    }
    int val = 0;
    int dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty!");
        }
        else{
            val = front.data;
            front = front.next;
        }
        return val;
    }
    int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty!");
        }
        else{
            val = front.data;
        }
        return val;
    }
    void display(){
        if(isEmpty()){
            System.out.println("Queue is empty!");
        }
        else{
            Node r = front;
            while(r != null){
                System.out.print(r.data+" ");
                r = r.next;
            }
        }
    }
    public static void main(String[] args) {
        QueueList ql = new QueueList();
        ql.enqueue(45);
        ql.enqueue(47);
        ql.enqueue(43);
        ql.enqueue(49);
        System.out.println("Your Queue List is:");
        ql.display();
        ql.dequeue();
        System.out.println("\nYour Queue List after deleting an element:");
        ql.display();
        System.out.println("\nValue at front: "+ ql.peek());
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\Queue> java QueueList       
Your Queue List is:
45 47 43 49 
Your Queue List after deleting an element:
47 43 49 
Value at front: 47 */