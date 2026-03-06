public class File8 {
    public static void main(String[] args) {
       for(int num=2; num<=20; num++){
        if(isPrime(num)){
            System.out.print(num+" ");
        }
       }
    }
    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i=2; i<=n/2; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
/* PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 4> java File8      
2 3 5 7 11 13 17 19
*/