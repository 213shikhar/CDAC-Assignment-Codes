import java.util.Scanner;
class Employee {
    int empCode;
    String empName, address;
    long phone;
    double da = 0.10, hra = 0.20;
}
class Manager extends Employee {
    double basicPay;
    void getDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Emp Code: ");
        empCode = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        empName = sc.nextLine();
        System.out.print("Enter Address: ");
        address = sc.nextLine();
        System.out.print("Enter Phone No: ");
        phone = sc.nextLong();
        System.out.print("Enter Basic Pay: ");
        basicPay = sc.nextDouble();
        sc.close();
    }
    void showDetails() {
        double total = basicPay + basicPay * da + basicPay * hra;
        System.out.println("\nManager Details:");
        System.out.println("Code: " + empCode + ", Name: " + empName);
        System.out.println("Address: " + address + ", Phone: " + phone);
        System.out.println("Total Salary: " + total);
    }
}
public class Q12 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Manager m = new Manager();
        int choice;
        do {
            System.out.println("\n1. Enter Manager Details");
            System.out.println("2. Display Manager Details");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    m.getDetails();
                    break;
                case 2:
                    m.showDetails();
                    break;
            }
        } while (choice != 3);
        sc.close();
    }   
}