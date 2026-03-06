// Question 4: Division Method with throws
// Create a static method named divide(int a, int b) that performs division. This method should not contain a try-catch block, but should use the throws keyword in its signature to declare that it might throw an ArithmeticException. Call this method from the main method and use a try-catch block in main to handle the potential exception.
public class Q4 {
    public static void main(String[] args) {
        try{
            int res = funcDiv(12, 0);
            System.out.println("Result: "+ res);
        }
        catch (ArithmeticException e){
            System.out.println("Divsion by 0. Not Allowed");
        }
    }
    static int funcDiv(int a, int b) throws ArithmeticException{
        return a/b;
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q4      
Divsion by 0. Not Allowed */