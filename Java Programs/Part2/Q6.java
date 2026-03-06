// Question 6: File Not Found Exception
// Write a program that attempts to open a file for reading using the java.io.FileInputStream class (or FileReader or Scanner with a File object). The file name should be a non-existent file, like "nonexistent_file.txt". The FileNotFoundException is a checked exception. Handle this exception using a try-catch block and print an error message including the file name that was not found.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Q6 {
    public static void main(String[] args){
        try{
            File file = new File("eg.txt");
            Scanner sc = new Scanner(file);
            sc.close();
        }
        catch(FileNotFoundException e){
            System.out.println("Error: "+e.getMessage() + " not found");
        }
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q6      
Error: eg.txt (The system cannot find the file specified) not found */