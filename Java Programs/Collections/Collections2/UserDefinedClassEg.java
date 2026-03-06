import java.util.*;
public class UserDefinedClassEg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee[] e = new Employee[3];
        System.out.println("Enter employee details: ");
        for(int i=0; i<3; i++){
            e[i] = new Employee(sc.nextInt(), sc.nextLine());
        }
        // displaying details
        System.out.println("Employees Details:");
        for(int i=0; i<3; i++){
            System.out.println(e[i]);
        }
        sc.close();
        // putting into a LinkedList
        LinkedList <Employee> le = new LinkedList<Employee>();
        for(int i=0; i<3; i++){
            le.add(e[i]);
        }
        // displaying
        System.out.println("Employees Details After Storing in the linked list:");
        for(int i=0; i<3; i++){
            System.out.println(e[i]);
        }

        // putting into a Stack
        Stack <Employee> se = new Stack<Employee>();
        for(int i =0; i<3; i++){
            se.push(e[i]);
        }
        System.out.println("Employees Details After Storing in the Stack:");
        for(int i=0; i<3; i++){
            System.out.println(e[i]);
        }
    }
}