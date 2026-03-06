import java.util.Scanner;
class BankAccount{
    String aName;
    int aNumber;
    String aType;
    float aBalance;
    // methods
    Scanner sc = new Scanner(System.in);
    void setValues(){
        System.out.println("Enter account holder name:");
        aName = sc.nextLine();
        System.out.println("Enter account number:");
        aNumber = sc.nextInt();
        System.out.println("Enter account type (Current or Savings):");
        aType = sc.next();
        System.out.println("Enter balance:");
        aBalance = sc.nextFloat();
    }
    void deposit(){
        System.out.println("Enter amount to deposit:");
        int amount = sc.nextInt();
        aBalance += amount;
        System.out.println("Your updated balance is: "+ aBalance);
    }
    void withdraw(){
        System.out.println("Enter amount to withdraw:");
        int amount = sc.nextInt();
        if(aBalance<amount){
            System.out.println("Low Balance! Can not withdraw amount.");
        }
        aBalance -= amount;
        System.out.println("Your updated balance is: "+ aBalance);
    }
    void displayInfo(){
        System.out.println("\nAccount Info.");
        System.out.println("Name: "+ aName);
        System.out.println("Balance: "+ aBalance);
    }
}
public class Assign1{
    public static void main(String[] args){
        BankAccount o1 = new BankAccount(); // allocating memory
        o1.setValues();
        o1.deposit();
        o1.withdraw();
        o1.displayInfo();
    }
}
/*
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs> javac Assign1.java
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs> java Assign1      
Enter account holder name:
Shikhar Sharma
Enter account number:
213000121
Enter account type (Current or Savings):
Savings
Enter balance:
10000
Enter amount to deposit:
5000
Your updated balance is: 15000.0
Enter amount to withdraw:
3000
Your updated balance is: 12000.0

Account Info.
Name: Shikhar Sharma
Balance: 12000.0
 */