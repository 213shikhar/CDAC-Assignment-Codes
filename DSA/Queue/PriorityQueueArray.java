public class PriorityQueueArray{
    int max;
    int[] arr;
    int front;
    int rear;
    
    PriorityQueueArray(){
        max = 10;
        arr = new int[max];
        front=rear=-1;
    }
    PriorityQueueArray(int max){
        this.max = max;
        arr = new int[max];
        this.front=this.rear=-1;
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
            System.out.println("Overflow");
        }
        if(isEmpty()){ front=0; }
        arr[rear++] = value;
    }
    int data=0;
    int dequeue(){
        if(isEmpty()){
            System.out.println("Underflow!");
        }
        else{
            for(int i=front; i<=rear; i++){
                if(arr[i]>data){
                    data = arr[i];
                }
            }            
        }
        return data;
    }

    void display(){
        for(int i=front; i<rear; i++){
            
        }
    } 
}