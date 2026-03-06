// Question 2: Array Index Out of Bounds
// Create a Java program that initializes an integer array of size 5. Ask the user for an index and a value to store at that index. Use a try-catch block to handle the ArrayIndexOutOfBoundsException if the user enters an invalid index. In the catch block, print the exception message and then print the valid index range (0 to 4).
import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter index 0-4: ");
        int idx = sc.nextInt();
        System.out.println("Enter value: ");
        int v = sc.nextInt();
        try{
            arr[idx]=v;
            System.out.println("Value stored successfully");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Exception -> " + e.getMessage());
        }
        sc.close();
    }
}
/*
 * PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q2      
Enter index 0-4: 
4
Enter value: 
90
Value stored successfully
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q2
Enter index 0-4: 
5
Enter value: 
54
Exception -> Index 5 out of bounds for length 5
 */