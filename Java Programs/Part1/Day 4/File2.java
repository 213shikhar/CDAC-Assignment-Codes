/*Write a function that takes three arguments from the user and returns their greater number out of them to the calling program. */
import java.util.Scanner;
public class File2 {
    static void maxNum(int a, int b, int c){
            if(a>b && a>c){
                System.out.println(a + " is greater than other two.");
            }
            else if(b>a && b>c){
                System.out.println(b + " is greater than other two.");
            }
            else{
                System.out.println(c + " is greater than other two.");
            }
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 numbers: ");
        int x=sc.nextInt();
        int y=sc.nextInt();
        int z=sc.nextInt();
        sc.close();
        // passing values to the function
        maxNum(x, y, z);
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 4> java File2
Enter 3 numbers: 
23 14 52
52 is greater than other two.
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 4> javac File2.java
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 4> java File2      
Enter 3 numbers: 
12 13 2 
13 is greater than other two.
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 4> java File2
Enter 3 numbers: 
15 11 8 
15 is greater than other two. */