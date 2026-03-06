import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();  // consume newline

        System.out.print("Enter book category (Children/Teen/Adult): ");
        String category = sc.nextLine();

        boolean eligible = false;

        if (age < 12 && category.equalsIgnoreCase("Children"))
            eligible = true;
        else if (age >= 12 && age <= 17 && 
                (category.equalsIgnoreCase("Children") || category.equalsIgnoreCase("Teen")))
            eligible = true;
        else if (age >= 18)
            eligible = true;

        System.out.println(eligible ? "Eligible to borrow." : "Not eligible to borrow.");
        sc.close();
    }    
}
