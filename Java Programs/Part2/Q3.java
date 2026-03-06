// Question 3: Number Format and Finally Block
// Write a program that prompts the user for a string input. Use Integer.parseInt(String) inside a try block to convert the string to an integer. Catch the NumberFormatException if the input is not a valid integer, and print an appropriate message. Include a finally block that always executes, regardless of whether an exception occurred, and prints the message: "Execution attempt finished."
import java.util.Scanner;
public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter some numbers");
        String str = sc.nextLine();
        try{
            int strNum = Integer.parseInt(str);
            System.out.println("You enetred: "+strNum);
        }
        catch (NumberFormatException e){
            System.out.println("Invalid number format. Enter vaid number: "+e.getMessage());
        }
        finally{
            System.out.println("Execution attempt completed!");
        }
        sc.close();
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q3      
Enter some numbers
45f1
Invalid number format. Enter vaid number: For input string: "45f1"
Execution attempt completed! */