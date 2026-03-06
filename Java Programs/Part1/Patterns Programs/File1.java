public class File1 {
    public static void main(String[] args) {
        /*
        * *
        * **
        * ***
        * ****
        * *****
        */
        for(int i=1; i<=5; i++){     // num of times lines will......
            for(int j=1; j<=i; j++){    // no. of row = no. cols
                System.out.print("* ");
            } 
            System.out.println();   // a new line after each line of row is done
        }
        System.out.println();


        /*
        * *****
        * *****
        * *****
        * *****
        * *****
        */
        for(int i=1; i<=5; i++){
            for(int j=1; j<=5; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();


        /*
        * *****
        * ****
        * ***
        * **
        * *
        */
        for(int i=1; i<=5; i++){
            for(int j=5; j>=i; j--){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        /*
        * *
        * **
        * ***
        * ****
        * *****
        * ****
        * ***
        * **
        * *
        */
        int n=5;
        for(int i=1; i<=2*n-1; i++){
            int col = i>n?2*n-i:i;
            for(int j=1; j<col; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        /*
         * ABCDDCBA
         * ABC  CBA
         * AB    BA
         * A      A
         */

        char k = 'A';
        int space = 1;
        for(int i=1;i<=4; i++){
            k='A';
            for(int j=4; j>=i;j--){     // first part
                System.out.print(k);
                k++;
            }

            for(int s=1; s<space; s++){     // second part
                System.out.print(" ");
            }

            for(int j=4; j>=1; j--){    // third part
                k--;
                System.out.print(k);
            }
            space += 2;
            System.out.print(k);
        }
    }    
}
