/*......The development team has assigned the task to John, the Senior Software Developer. However, in the initial phase of development, John needs to create the user interface and create the application only for a single user. Help John to achieve the preceding requirement */
import java.util.Scanner;
class HelpDesk{
	String request;
	boolean currReq;
	// method 1 logging new isssues
	void logRequest(String issue){
		if(currReq){
			System.out.println("A request is already being handled! Come back later.");
		}
		else{	
			this.request = issue;
			this.currReq = true;
			System.out.println("Your isssue " + request + " has been registered!");
		}
	}
	// method 2 -> handling issue
	void issueHandle(){
		if(currReq){
			System.out.println("Your request is being handled!");
		}
		else{
			System.out.println("Your issue is resolved!");
		}
	}
	// method 3 -> viewing requests
	void viewRequest(){
		if(currReq){
			System.out.println("Your issue: "+request);
		}
		else{
			System.out.println("No pending request");
		}
	}
}
class File9{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		HelpDesk h1 = new HelpDesk();
		// take choice
		System.out.println("1. Log Issue\n2. Handle Issue\n3. View Issue\n4. Exit");
        int ch=0;
        String issue;
		while(ch!=4){
			System.out.println("Enter your choice: ");
			ch = sc.nextInt();	
            sc.nextLine();
			switch(ch){
				case 1:
					System.out.println("Enter your issue: ");
					issue = sc.nextLine();
					h1.logRequest(issue);
					break;
				case 2:
					h1.issueHandle();
					break;
				case 3:
					h1.viewRequest();
					break;
				case 4:
					System.out.println("Exiting....");
					break;
				default:
					System.out.println("Invalid choice! Enter again.");
			}
		}
        sc.close();
	}
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 4> java File9      
1. Log Issue
2. Handle Issue
3. View Issue
4. Exit
Enter your choice: 
1
Enter your issue: 
issue1
Your isssue issue1 has been registered!
Enter your choice:
1
Enter your issue: 
issue1
A request is already being handled! Come back later.
Enter your choice:
2
Your request is being handled!
Enter your choice:
3
Your issue: issue1
Enter your choice:
4
Exiting.... */