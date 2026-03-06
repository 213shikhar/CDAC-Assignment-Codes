// Question 7: Multiple Catch Blocks
// Create a program that: Prompts the user for a file name. Attempts to read the first line of the file (this will throw FileNotFoundException if the file doesn't exist). If a line is read, attempts to convert it to an integer (this can throw NumberFormatException). Implement multiple catch blocks (most specific first) to handle both FileNotFoundException and NumberFormatException with different, descriptive messages for each. Include a final, general catch block for Exception to catch any other unforeseen issues.
import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;
public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter file name: ");
        String fileName = sc.nextLine();
        try{
            File file = new File(fileName);
            Scanner sc2 = new Scanner(file);

            if(sc2.hasNextLine()){
                String line = sc2.nextLine();
                int num = Integer.parseInt(line);
                System.out.println("First Line as integerL: "+num);
            }
            sc2.close();
        }
        catch(FileNotFoundException e){
            System.out.println("File Not found - > "+ fileName);
        }
        catch(NumberFormatException e){
            System.out.println("First line not a valid int.");
        }
        catch(Exception e){
            System.out.println("Unexpected error "+ e.getMessage());
        }
        sc.close();
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q7      
Enter file name: 
eg.txt
First line not a valid int.
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> javac Q7.java
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q7      
Enter file name: 
eg.txt
First Line as integerL: 1234567889 */