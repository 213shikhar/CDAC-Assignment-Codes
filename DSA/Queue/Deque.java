public class Deque {
    int max;
    int[] arr;
    int front, rear;
    
    Deque(){
        max=10;
        arr=new int[max];
        front = rear = -1;
    }

    Deque(int max){
        this.max=max;
        this.arr=new int[max];
        this.front = this.rear = -1;
    }

    boolean isFull(){
        if(front == (rear+1)%max){
            return true;
        }
        else{
            return false;
        }
    }

    boolean isEmpty(){
        if(front==-1){
            return true;
        }
        else{
            return false;
        }
    }

    void enqueueFront(int value){
        if(isFull()){
            System.out.println("Overflow!");
        }
        else{
            if(isEmpty()){
                front=rear=0;
                arr[front]=value;
            }
            else if(front!=0){  // aage se khaali
                front--;
            }
            else{   // making space
                for(int i=rear; i>=front; i--){
                    arr[i+1] = arr[i];
                }
                arr[front]=value;
                rear++;
            }
        }
    }

    void enqueueRear(int value){
        if(isFull()){
            System.out.println("Overflow!");
        }
        else{
            if(isEmpty()){
                front=rear=0;
                arr[rear]=value;
            }
            else{
                rear++;
                arr[rear]=value;
            }
        }
    }
    int data=0;
    int dequeueFront(){
        if(isEmpty()){
            System.out.println("underflow!");
        }
        else{
            data=arr[front];
            arr[front]=0;
            front++;
        }
        return data;
    }

    int dequeueRear(){
        if(isEmpty()){
            System.out.println("undrflow!");
        }
        else{
            data=arr[rear];
            arr[rear]=0;
            rear--;
        }
        return data;
    }

    void display(){
        if(isEmpty()){
            System.out.println("underflow!");
        }
        else{
            for(int i=front; i<=rear; i++){
                System.out.println(arr[i]+" ");
            }
        }
    }

    public static void main(String[] args) {
        Deque dq = new Deque();
        dq.enqueueFront(45);
        dq.enqueueFront(49);
        dq.enqueueFront(41);
        dq.enqueueFront(67);

        dq.enqueueRear(57);
        dq.enqueueRear(12);
        dq.enqueueRear(61);
        System.out.println("Main Deque");
        dq.display();

        dq.dequeueFront();
        dq.dequeueRear();
        System.out.println("Deque after deletion");
        dq.display();
    }
}