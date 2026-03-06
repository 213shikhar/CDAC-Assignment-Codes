import java.util.Scanner;
public class File7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[][] = new int[3][3];
        int b[][] = new int[3][3];
        int c[][] = new int[3][3];

        System.out.println("Enter elements a[][]: ");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements b[][]: ");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                b[i][j] = sc.nextInt();
            }
        }
        sc.close();
        // adding to c [][]
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                c[i][j] = a[i][j]+b[i][j];
            }
        }

        System.out.println("Elements after adding: ");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                System.out.print(c[i][j] + " ");
            }
        }
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> java File7      
Enter elements a[][]: 
2 1 4 2 3 6 7 4 8
Enter elements b[][]: 
2 1 6 3 8 9 2 5 7
Elements after adding: 
4 2 10 5 11 15 9 9 15 */