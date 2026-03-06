import java.util.Scanner;
public class File3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter elements: ");
        for(int i=0; i<a.length; i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Enter Element to search: ");
        int k = sc.nextInt();
        sc.close();
        int i =0;
        for(i=0; i<a.length; i++){
            if(a[i]==k){
                System.out.println("Element "+k+" found at index "+i);
                break;
            }
        }
        if(i==a.length){
            System.out.println("Element Not Found!");
        }
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> java File3      
Enter size of array: 
5
Enter elements: 
12 13 14 11 16
Enter Element to search: 
11
Element 11 found at index 3 */
