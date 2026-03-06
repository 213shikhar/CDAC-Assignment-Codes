import java.util.*;
public class CompareToExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee[] e = new Employee[3];
        for(int i=0; i<3; i++){
            e[i] = new Employee(sc.nextInt(), sc.nextLine());
        }
        TreeSet <Employee> tse = new TreeSet<Employee>();
        for(int i=0; i<3; i++){
            tse.add(e[i]);
        }
        // displaying -> there will be exception if compareTo() not implemented in your user defined class
        System.out.println("Displaying TreeSet of Employee class using compareTo(): ");
        for(int i =0;i<3; i++){
            System.out.println(e[i]);
        }

        // TreeMap Example
        TreeMap <Employee, String> tme = new TreeMap<Employee, String>();
        System.out.println("Displaying TreeMap of Employee class using compareTo(): ");
        for(int i =0;i<3; i++){
            tme.put(e[i], "SDE");
        }
        // displaying 
        System.out.println(tme);
        sc.close();
    }
}
