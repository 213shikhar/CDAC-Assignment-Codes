public class CircularQueueArray {
    int[] queue;
    int front;
    int rear;
    int size;
    int capacity;

    // Constructor
    CircularQueueArray(int capacity) {
        this.capacity = capacity;
        this.queue = new int[capacity];
        this.front = -1;
        this.rear = -1;
        this.size = 0;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public boolean isFull() {
        return size == capacity;
    }
    boolean isFull2(){
        if((front == 0 && rear == capacity-1)||front==rear+1){
            return true;
        }
        else{
            return false;
        }
    }
    public void enqueue(int data) {
        if (isFull2()) {
            System.out.println("Queue is full.");
            return;
        }
        if (front == -1)
            front = 0;
        rear = (rear + 1) % capacity;
        queue[rear] = data;
        size++;
        System.out.println(data + " enqueued to queue.");
    }
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return;
        }
        int removedData = queue[front];
        System.out.println(removedData + " dequeued from queue.");
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
        size--;
    }
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return queue[front];
    }
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.print("Circular Queue elements: ");
        int i = front;
        while (true) {
            System.out.print(queue[i] + " ");
            if (i == rear)
                break;
            i = (i + 1) % capacity;
        }
        System.out.println();
    }
    public void display2() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.print("Circular Queue elements: ");
        for(int i=front; i<=rear; i++){
            System.out.print(queue[i]+" ");
        }
    }
    public static void main(String[] args) {
        CircularQueueArray cqa = new CircularQueueArray(5);
        cqa.enqueue(10);
        cqa.enqueue(20);
        cqa.enqueue(30);
        cqa.enqueue(40);
        cqa.enqueue(50);
        // cqa.enqueue(55);
        System.out.println("Your Queue:");
        cqa.display2();
        // System.out.println("Your Queue after deleting an element:");
        // cqa.dequeue();
        // cqa.display();
        // System.out.println("Front element: " + cqa.peek());
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\Queue> java CircularQueueArray
10 enqueued to queue.
20 enqueued to queue.
30 enqueued to queue.
40 enqueued to queue.
50 enqueued to queue.
Your Queue:
Circular Queue elements: 10 20 30 40 50
Your Queue after deleting an element:
10 dequeued from queue.
Circular Queue elements: 20 30 40 50
Front element: 20 */