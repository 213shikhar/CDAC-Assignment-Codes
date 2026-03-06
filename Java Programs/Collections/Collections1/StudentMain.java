import java.util.*;
class Student{
    String sname;
    int sroll;
    int smarks;

    Student(String sn, int sr, int sm){
        this.sname = sn;
        this.sroll = sr;
        this.smarks = sm;
    }
    
    void displayStudent(){
        System.out.println(sname+" "+sroll+" "+smarks);
    }
}
public class StudentMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList <Student> ls = new LinkedList<Student>();
        Student[] s = new Student[3];
        for(int i=0; i<3; i++){
            s[i] = new Student(sc.next(), sc.nextInt(), sc.nextInt());
            ls.add(s[i]);   // adding inside linked list
        }
        System.out.println();
        // displaying result from linked list
        for(Student st : ls){
            st.displayStudent();
        }
        sc.close();
    }
}