// Question 1: Arithmetic Exception
// Write a Java program that prompts the user to enter two integers, x and y. Implement a try-catch block to calculate x/y. Catch the ArithmeticException if the user enters y=0 and print a user-friendly error message instead of crashing the program.
import java.util.Scanner;
public class Q1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x: ");
        int x = sc.nextInt();
        System.out.print("Enter y: ");
        int y = sc.nextInt();
        try {
            int result = x / y;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed!");
        }
        sc.close();
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q1
Enter x: 2
Enter y: 4
Result: 0
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q1
Enter x: 2
Enter y: 0
Error: Division by zero is not allowed! */