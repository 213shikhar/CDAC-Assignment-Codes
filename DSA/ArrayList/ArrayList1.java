import java.util.Scanner;
public class ArrayList1 {
    int max;
    int[] arr;
    int count;
    ArrayList1(){ // default constructor
        max=10;
        arr = new int[max];
        count=0;
    }
    ArrayList1(int max){ // param constructor with getting max 
        this.max = max;
        arr = new int[max];
        count=0;
    }

    void create(int n){
        if(count+n>max){
            update(max*2);
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter "+n+" elements: ");
        for(int i = count; i<count+n; i++){
            arr[i]=sc.nextInt();
        }
        count=count+n;
    }
    int size(){
        return count;
    }
    int capacity(){
        return max;
    }
    void update(int uVal){
        max=uVal;
        // creating a new array with new Size
        int[] newArr = new int[max];
        // copying
        for(int i=0; i<count; i++){
            newArr[i] = arr[i];
        }
        arr = newArr; // updating  arr (it is now newArr)
    }
    void display(){
        if(count==0){
            System.out.println("Empty Array");
        }
        for(int i=0; i<count; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    void insertBetween(int value, int pos){
        pos=pos-1;
        if(count==max){
            update(max*2);
        }
        else{
            if(pos>=count){
                System.out.println("Invalid position");
            }
            else{
                for(int i=count; i>=pos; i--){
                    arr[i]=arr[i-1];
                }
                arr[pos] = value;
            }
        }
    }
    void append(int val){
        if(count==max){
            update(max*2);
        }
        arr[count++] = val;
    }
    public static void main(String[] args) {
        ArrayList1 a1 = new ArrayList1();
        a1.create(5);
        a1.display();
        System.out.println("Capacity" + a1.capacity());
        System.out.println("Size" + a1.size());
        a1.create(6);
        a1.display();
        System.out.println("Capacity" + a1.capacity());
        System.out.println("Size" + a1.size());
        a1.insertBetween(455, 2);
        a1.append(6677);
        a1.display();
    }
}