import java.util.Scanner;
public class Assign2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take employee details
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Base Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine(); // consume newline

        System.out.print("Enter Department Name (accounts/marketing): ");
        String dept = sc.nextLine().toLowerCase();  // normalize input

        double bonus = 0;
        double incentive = 0;

        switch (dept) {
            case "accounts":
                bonus = 2000;
                break;

            case "marketing":
                incentive = 3000;
                break;

            default:
                System.out.println("Invalid department entered! No extra benefits applied.");
        }

        double totalSalary = salary + bonus + incentive;

        // Display complete record
        System.out.println("Name: " + name);
        System.out.println("Department: " + dept);
        System.out.println("Base Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Incentive: " + incentive);
        System.out.println("Total Salary: " + totalSalary);
        sc.close();
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs> java Assign2      
Enter Employee Name: Shikhar Sharma
Enter Base Salary: 1200000
Enter Department Name (accounts/marketing): marketing

Name: Shikhar Sharma
Department: marketing
Base Salary: 1200000.0
Bonus: 0.0
Incentive: 3000.0
Total Salary: 1203000.0 */