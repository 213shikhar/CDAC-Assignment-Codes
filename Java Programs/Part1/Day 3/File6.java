import java.util.Scanner;
public class File6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 10 numbers: ");
        int a[] = new int[10];
        for(int i=0; i<10; i++){
            a[i]=sc.nextInt();
        }
        sc.close();
        int ec=0; 
        int oc=0;
        for(int i=0; i<10; i++){
            if(a[i]%2==0){
                ec++;
            }
            else{
                oc++;
            }
        }
        System.out.println("Odd numbers: "+oc+" Even numbers: "+ec);
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> java File6      
Enter 10 numbers: 
23 15 48 22 33 13 78 21 19 58
Odd numbers: 6 Even numbers: 4 */
