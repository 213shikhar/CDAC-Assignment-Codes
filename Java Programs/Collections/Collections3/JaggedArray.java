import java.util.Scanner;
public class JaggedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int studentScores[][] = new int [3][];
        for(int i=0; i<3; i++){
            System.out.println("Enter no. subject of student "+i);
            int c = sc.nextInt();
            studentScores[i] = new int[c];
            System.out.println("Enter "+c+" subjects marks:");
            for(int j=0; j<c; j++){
                studentScores[i][j] = sc.nextInt();
            };
        }

        // display
        System.out.println("Your Student Data:");
        for(int i=0; i<3; i++){
            for(int j=0; j<studentScores[i].length; j++){
                System.out.print(studentScores[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
