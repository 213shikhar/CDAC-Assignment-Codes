// Q5 define a custom unchecked exception class named InvalidInputException that extends RuntimeException. Write a method processInput(int number). Inside this method, if the number is negative, use the throw keyword to explicitly throw a new InvalidInputException with a message like "Input cannot be negative." Call processInput() from the main method. Since it's an unchecked exception, you are not required to use a try-catch block or throws (but you can optionally use try-catch in main to handle it).
class InvalidException extends RuntimeException{
    public InvalidException(String message){
        super(message);
    }
}
public class Q5 {
    static void processInput(int number){
        if (number<0){
            throw new InvalidException("Input can't be negative");
        }
    }
    public static void main(String[] args) {
        try{
            processInput(-8);
        }
        catch(InvalidException e){
            System.out.println("Caught Exception: "+e.getMessage());
        }
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Part3> java Q5      
Caught Exception: Input can't be negative */