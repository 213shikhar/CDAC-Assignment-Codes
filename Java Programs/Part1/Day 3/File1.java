import java.util.Scanner;
public class File1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println("Enter 5 elements:");
        for(int i =0; i<5; i++){
            a[i] = sc.nextInt();
        }
        System.out.println("Array elements: ");
        for(int i=0; i<5; i++){
            System.out.print(a[i]+" ");
        }
        int counter = 0;
        System.out.println("\nArray elements > 100: ");
        for(int i=0; i<5; i++){
            if(a[i] > 100){
                System.out.print(a[i]+" ");
                counter++;
            }
        }
        System.out.println();
        System.out.println("Number of elements > 100: "+counter);
        sc.close();
    }    
}

/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> javac File1.java
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> Java File1      
Enter 5 elements:
23 112 110 102 65
Array elements: 
23 112 110 102 65
Array elements > 100:
112 110 102
Number of elements > 100: 3 */