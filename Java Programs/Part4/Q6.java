import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Scanner;
class Employee implements Serializable {
    int empno;
    String name;
    String address;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Emp No: ");
        empno = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Address: ");
        address = sc.nextLine();
        sc.close();
    }
    void display() {
        System.out.println("Emp No: " + empno);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}
public class Q6 {
public static void main(String[] args) {
        Employee e = new Employee();
        e.input();
        e.display();

        // Write object to file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Employee.dat"))) {
            oos.writeObject(e);
            System.out.println("Employee data saved to file.");
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        // Read object from file
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Employee.dat"))) {
            Employee emp = (Employee) ois.readObject();
            System.out.println("\nData read from file:");
            emp.display();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }    
}