import java.util.Scanner;
public class File4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a[] = new String[5];
        System.out.println("Enter 5 names: ");
        for(int i=0; i<5; i++){
            a[i]=sc.next();
        }
        System.out.println("Entered names are: ");
        for(int i=0; i<5; i++){
            System.out.print(a[i].substring(0,1).toUpperCase()+a[i].substring(1)+ " ");
        }
        sc.close();
    }
}

/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> java File4      
Enter 5 names: 
shikhar rohit satyam shivam sundaram
Entered names are: 
Shikhar Rohit Satyam Shivam Sundaram */