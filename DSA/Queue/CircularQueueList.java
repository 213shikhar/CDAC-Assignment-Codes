class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
public class CircularQueueList {
    Node front, rear;
    int size;
    int capacity;
    CircularQueueList(int capacity) {
        this.front = this.rear = null;
        this.size = 0;
        this.capacity = capacity;
    }
    boolean isEmpty() {
        return front == null;
    }
    boolean isFull() {
        return size == capacity;
    }
    void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot enqueue " + data);
            return;
        }
        Node newNode = new Node(data);
        if (front == null) {
            front = rear = newNode;
            rear.next = front;
        } 
        else {
            rear.next = newNode;
            rear = newNode;
            rear.next = front;
        }
        size++;
        System.out.println(data + " enqueued to circular queue.");
    }
    void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return;
        }
        int removedData = front.data;
        if (front == rear) {
            front = rear = null;
        } 
        else {
            front = front.next;
            rear.next = front;
        }
        size--;
        System.out.println(removedData + " dequeued from circular queue.");
    }
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return front.data;
    }
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        Node temp = front;
        System.out.print("Circular Queue elements: ");
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != front);
        System.out.println();
    }
    public static void main(String[] args) {
        CircularQueueList cq = new CircularQueueList(4); // capacity = 4
        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.enqueue(40);
        System.out.println("Your Queue:");
        cq.display();
        cq.dequeue();
        System.out.println("\nQueue after removing an element:");
        cq.display();
        System.out.println("Front element: " + cq.peek());
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\Queue> java CircularQueue
10 enqueued to circular queue.
20 enqueued to circular queue.
30 enqueued to circular queue.
40 enqueued to circular queue.
Your Queue:
Circular Queue elements: 10 20 30 40 
10 dequeued from circular queue.
Queue after removing an element:
Circular Queue elements: 20 30 40 
Front element: 20 */