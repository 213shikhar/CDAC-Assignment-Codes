public class RecursionPrograms {
    static int fact(int n){
        if(n==0||n==1){
            return 1;
        }
        return n*fact(n-1);
    }

    static boolean isPrime(int n, int i){
        if(n<=2){   // base case
            return n==2;
        }
        if(n%i==0){
            return false;
        }
        if(i*i>n){
            return true;
        }
        return isPrime(n, i+1);
    }

    static void printDigit(int n){
        if(n==0){
            return;
        }
        printDigit(n/10);
        System.out.println(n%10+" ");
    }
    static int sumOfDig(int n){
        if(n==0){
            return 0;
        }
        return (n%10)+sumOfDig(n/10);
    }

    static int reverseNum(int n, int rev){
        if(n==0){
            return 0;
        }
        rev=rev*10 + n%10;
        return reverseNum(n/10, rev);
    }
    public static void main(String[] args) {
        //fact(5);
    //    System.out.println(isPrime(15, 2));
    // printDigit(4628797);
    
    System.out.println(sumOfDig(567));
    }
}