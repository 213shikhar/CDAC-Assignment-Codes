/*create a class student1 which has fields name , age, marks. Initialize the variable using parameterized constructor. Print all the data of a student inside show method of class recordstudent using message passing. call show method in main. */
class Student1{
	String name;
	int age;
	int marks;
	Student1(String n, int a, int m){
		name = n;
		age = a;
		marks = m;
	}
}
// another class
class RecordStudent{
	void show(Student1 s){
		System.out.println("Name: "+s.name+" Age: "+ s.age+" Marks: "+s.marks);
	}
}
public class File6 {
    public static void main(String[] args) {
        Student1 s1 = new Student1("Shikhar", 22, 98);
		RecordStudent s2 = new RecordStudent();
		s2.show(s1);	// passing object of first class to second class and calling show method
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 4> java File6
Name: Shikhar Age: 22 Marks: 98 */