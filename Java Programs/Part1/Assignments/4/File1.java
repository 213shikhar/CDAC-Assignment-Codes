/*1. Write a java program to ask a String from user
    a) Using command line argument
    b) Another string is asked from user using Scanner object
    c) Pass both the Strings to a function check which return true if both strings are having same value and false otherwise.
 */
import java.util.Scanner;
public class File1{
	public static void main(String[] args){
        System.out.println("Your string through cli is:");
		for(String k:args){
			System.out.println(k);
		}
    scannerInput();
	System.out.println(strFunc("shikhar", "Shikhar"));
	}
	public static void scannerInput(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String (User input): ");
		String s = sc.nextLine();
		System.out.println(s);
        sc.close();
	}
	public static Boolean strFunc(String s1, String s2){
		if(s1.equalsIgnoreCase(s2)){	// checking if strings are equal or not
			return true;
		}
        return false;
	}
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Assignments\4> java File1 "myString1" "mystring2" "mystring3"
Your string through cli is:
myString1
mystring2
mystring3
Enter String (User input): 
hello shikhar world
hello shikhar world
true */