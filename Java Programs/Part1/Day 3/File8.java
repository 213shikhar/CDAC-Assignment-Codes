import java.util.Scanner;
public class File8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter elements: ");
        for(int i = 0; i<n; i++){
            a[i]=sc.nextInt();
            // adding 10 to each element
            a[i]+=10;
        }
        sc.close();
        // checking if more than 50
        System.out.println("Elements after adding 10 and more than 50 are: ");
        for(int i=0; i<a.length; i++){
            if(a[i]>50){
                System.out.print(a[i]+" ");
            }
        }
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> java File8      
Enter size of array: 
5
Enter elements: 
34 46 22 65 42
Elements after adding 10 and more than 50 are: 
56 75 52 */