public class QueueArray {
    int max;
    int front;
    int rear;
    int[] arr;
    QueueArray(){
        max=10;
        front=rear=-1;
        arr = new int[max];
    }
    QueueArray(int m){
        this.max=m;
        this.front=this.rear=-1;
        this.arr = new int[max];
    }
    boolean isEmpty(){
        if(front == -1){
            return true;
        }
        else{
            return false;
        }
    } 
    boolean isFull() {
        if(rear == max-1){
            return true;
        }
        else{
            return false;
        }
    }
    void enqueue(int value){
        if(isFull()){
            System.out.println("Full Queue!");
        }
        else{
            arr[++rear] = value;
            if(isEmpty()){
                front=0;
            }
        }
    }
    int val=0;
    int dequeue(){
        if (isEmpty()) {
            System.out.println("Queue is empty! Cannot dequeue.");
            return -1;
        }
        val = arr[front];
        arr[front] = 0;
        if (isEmpty()) {
            front = rear = -1;
        } 
        else {
            front = (front + 1) % max;
        }
        return val;
    }
    int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty!");
        }
        else{
            val = arr[front];
        }
        return val;
    }
    void display(){
        if(isEmpty()){
            System.out.println("Queue is empty!");
        }
        else{
            for(int i=front; i<=rear; i++){
                System.out.print(arr[i]+" ");
            }
        }
    }
    public static void main(String[] args) {
        QueueArray qr = new QueueArray();
        qr.enqueue(46);
        qr.enqueue(42);
        qr.enqueue(47);
        qr.enqueue(44);
        qr.display();
        System.out.println("\nRemoving element: "+qr.dequeue());
        System.out.println("\nQueue after removing element!");
        qr.display();
        System.out.println("\nelement at front");
        System.out.println(qr.peek());
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\Queue> java QueueArray      
46 42 47 44 
Removing element: 46
Queue after removing element!
42 47 44 
element at front
42 */