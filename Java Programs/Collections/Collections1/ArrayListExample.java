import java.util.*;
class Library{
    String bname;
    String bauthor;
    int price;
    Library(String bn, String ba, int p){
        this.bname = bn;
        this.bauthor = ba;
        this.price = p;
    }
    void displayBook(){
        System.out.println(bname+" "+bauthor+" "+price);
    }
}
public class ArrayListExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library[] l = new Library[3];
        System.out.println("Enter Book Details");
        // ArrayList object
        ArrayList<Library> al = new ArrayList<Library>();
        for(int i =0;i<3;i++){
            l[i] = new Library(sc.next(), sc.next(), sc.nextInt());
            al.add(l[i]);
        }
        // displaying
        System.out.println("Book details:");
        Iterator<Library> i = al.iterator();
        while(i.hasNext()){
            Library b = i.next();
            b.displayBook();
        }
        sc.close();
    }
}