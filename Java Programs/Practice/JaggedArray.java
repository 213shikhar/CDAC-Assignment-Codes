import java.util.Scanner;
public class JaggedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no. of rows: ");
        int r = sc.nextInt();
        int x[][] = new int [r][];

        for(int i=0; i<r; i++){
            System.out.println("Enter no. of elements in row no. "+(i+1));
            int c = sc.nextInt();
            x[i] = new int[c];  // allocating space for cols -> IMPORTANT
            System.out.println("Enter "+c+" elements:");
            for(int j=0; j<c; j++){
                x[i][j] = sc.nextInt();
            }
        }

        // display
        System.out.println("Your Jagged Array:");
        for(int i=0; i<r; i++){
            for(int j=0; j<x[i].length; j++){
                System.out.print(x[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}