public class StackArray {
    int max;
    int arr[];
    int top;
    StackArray(){
        max=10;
        arr = new int[max];
        top = -1;
    }
    StackArray(int max){
        this.max=max;
        arr = new int[max];
        top = -1;
    }
    boolean isEmpty(){
        if(top == -1){
            return true;
        }
        return false;
    }
    boolean isFull(){
        if(top == max-1){
            return true;
        }
        return false;
    }
    void push(int value){
        if(isFull()){
            System.out.println("Connot insert any more: Overflow");
        }
        else{
            arr[++top] = value;
        }
    }
    int data;
    int pop(){
        if (isEmpty()){
            System.out.println("Connot delete: underflow");
        }
        else{
            data = arr[top];
            arr[top] = 0;
            top--;
        }
        return data;
    }
    int peek(){
        if (isEmpty()){
            System.out.println("Connot delete: underflow");
        }
        else{
            data = arr[top];
        }
        return data;
    }
        boolean flag = false;
    void sort(){
        int n = top+1;
        for(int i=0; i<n; i++){
            for(int j=0; j<n-1-i; j++){
                if(arr[j]>arr[j+1]){
                    int t = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = t;
                }
            }
        }
        flag=true;
        display();
    }
    void searchBinary(int low, int high, int key){
        if(low > high){
            System.out.println("Not Found!");
        }
        int mid = (low+high)/2;
        if (arr[mid] == arr[key]){
            System.out.println("Element found!");
        }
        else if(arr[mid]<key){
            searchBinary(mid+1, high, key);
        }
        else{
            searchBinary(low, mid-1, key);
        }
    }
    void display(){
        if (isEmpty()){
            System.out.println("Connot delete: Underflow");
        }
        else{
            for(int i=top; i>=0; i--){
                System.out.println(arr[i]);
            }
        }
    }
    public static void main(String[] args) {
        StackArray sao = new StackArray();
        sao.push(48);
        sao.push(40);
        sao.push(34);
        sao.push(12);
        System.out.println("Your Stack is:");
        sao.display();
        System.out.println("Peeking last element: "+sao.peek());
        System.out.println("Deleting last 2 elements: "+sao.pop()+", "+sao.pop());
        System.out.println("Your Stack after removing last 2 element is: ");
        sao.display();
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\Stack> java StackArray      
Your Stack is:
12
34
40
48
Peeking last element: 12
Deleting last 2 elements: 12, 34
Your Stack after removing last 2 element is:
40
48 */