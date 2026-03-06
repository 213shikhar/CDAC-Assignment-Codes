/*Create a class named Student with the following private fields:
studentId (int)
name (String)
gpa (double)
If the Student class is to be stored in a TreeSet<Student>, it must define an ordering.
Modify the Student class so that it implements the Comparable<Student> interface.Implement the compareTo() method to define the natural ordering of students based primarily on their studentId in ascending order.
Create a main class (e.g., TreeSetLab).Instantiate a TreeSet<Student>.Add the following Student objects to the set:
S1: (101, "Alice", 3.8)
S2: (105, "Bob", 3.2)
S3: (101, "Charlie", 3.5)
S4: (103, "David", 4.0)
S5: (101, "Alice", 3.8) - (Should test the uniqueness constraint)
Iterate and print all elements in the TreeSet and observe the order. */
import java.util.*;
class Student implements Comparable<Student>{
    private int studentId;
    private String studentName;
    private double gpa;
    Student(int sid, String sname, double gpa){
        this.studentId = sid;
        this.studentName = sname;
        this.gpa = gpa;
    }
    int getStudentId(){
        return studentId;
    }
    String getStudentName(){
        return studentName;
    }
    double getGrades(){
        return gpa;
    }
    @Override
    public int compareTo(Student so){   // public mandatory
        return Integer.compare(this.studentId, so.studentId);
    }
    @Override
    public String toString(){ // public mandatory
        return studentId+" "+studentName;
    }
}
public class File2 {
    public static void main(String[] args) {
        TreeSet<Student> ts = new TreeSet<Student>();
        ts.add(new Student(101, "Alice", 3.8));
        ts.add(new Student(105, "Bob", 3.2));
        ts.add(new Student(101, "Charlie", 3.5));
        ts.add(new Student(103, "David", 4.0));
        ts.add(new Student(101, "Alice", 3.8));

        for(Student s: ts){
            System.out.println(s);
        }
        // using iterator
        Iterator i = ts.iterator();
        while(i.hasNext()){
            System.out.println(i.next());
        }
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Practice> java File2      
101 Alice
103 Davod
105 Bob */