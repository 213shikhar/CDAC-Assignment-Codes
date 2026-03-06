class A{
	private static A ao = new A();	// created a private static instance of the class

	private A(){	// constr is private, no one can use it
		System.out.println("a singleton object created");
	}

	public static A getObject(){	// getting the object
		return ao;
	}

	public void showMessage(){
		System.out.println("this is a message!");
	}
}
public class File7{
	public static void main(String [] args){
		A r1 = A.getObject();
		A r2 = A.getObject();
		r1.showMessage();
		System.out.println(r1 == r2);
	}
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 4> java File7
a singleton object created
this is a message!
true */