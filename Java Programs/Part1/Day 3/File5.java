import java.util.Scanner;
public class File5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name[] = new String[7];
        System.out.println("Enter names");
        for(int i=0; i<7; i++){
            name[i]=sc.next();
        }
        System.out.println("Enter the name to search: ");
        String key = sc.next();
        sc.close();
        for(int i=0; i<7; i++){
            if(name[i].equalsIgnoreCase(key)){
                System.out.println("Name Found: "+key);
            }
        }
    }
}
/*
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> java File5      
Enter names
shikhar rohit satyam shivam sundaram raghav piyush
Enter the name to search: 
sundaram
Name Found: sundaram
 */
