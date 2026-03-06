class Node{
    int data;
    Node next;
    Node(){
        data = 0;
        next = null;
    }
    Node(int d){
        this.data = d;
        this.next = null;
    }
}
public class StackLinkedList {
    Node top;
    StackLinkedList(){
        top = null;
    }
    void push(int value){
        // check for overflow
        Node newNode = null;
        newNode = new Node(value);
        // overflow
        // if(newNode == null){
        //     System.out.println("Overflow!");
        // }
        newNode.next = top;
        top = newNode;
    }
    boolean isEmpty(){
        if(top == null){
            return true;
        }
        return false;
    }
    int pop(){
        int d=0;
        if(isEmpty()){
            System.out.println("Underflow");
        }
        d = top.data;
        top = top.next;
        return d;
    }
    int peek(){
        if(isEmpty()){
            System.out.println("Underflow");
        }
        return top.data;
    }
    void display(){
        if(isEmpty()){
            System.out.println("Underflow");
        }
        Node r = top;
        while(r!=null){
            System.out.println(r.data);
            r=r.next;
        }
    }
    public static void main(String[] args) {
        StackLinkedList slo = new StackLinkedList();
        slo.push(34);
        slo.push(10);
        slo.push(47);
        slo.push(4);
        System.out.println("Your Stack is");
        slo.display();
        System.out.println();
        System.out.println("Popped element: "+slo.pop());
        System.out.println("top pointing to: "+slo.peek());
        System.out.println("Stack after operations:");
        slo.display();
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\Stack> java StackLinkedList
Your Stack is
4
47
10
34
Popped element: 4
top pointing to: 47
Stack after operations:
47
10
34 */