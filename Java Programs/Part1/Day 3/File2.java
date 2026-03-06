public class File2 {
    public static void main(String[] args){
	String name = args[0];
	int age = Integer.parseInt(args[1]);
	double salary = Double.parseDouble(args[2]);
	double bonus;
	if (salary > 10000){
		bonus = 0.2*salary;
	}
	else{
		bonus = 0.3*salary;
	}
	salary+=bonus;
	System.out.println("Name: "+ name);
	System.out.println("Age: "+ age);
	System.out.println("Salary: "+ salary);
}    
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> Java File2 "Shikhar" 22 12000
Name: Shikhar
Age: 22
Salary: 14400.0*/