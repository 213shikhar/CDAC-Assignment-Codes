class Resource{
    public static int totalResourceCreated=0;
    public final int MAX_CHECKOUT_DAYS=14;
    String title;
    String resourceType;
    Resource(String title, String resourceType){
        this.title=title;
        this.resourceType=resourceType;
        totalResourceCreated++;
    }
    boolean isOverdue(int daysPassed){
        boolean loanExceeded = daysPassed>MAX_CHECKOUT_DAYS;
        return loanExceeded;
    }
    void displayInfo(){
        System.out.println("Title: "+title);
        System.out.println("Type: "+resourceType);
        System.out.println("Max Checkout Days: "+MAX_CHECKOUT_DAYS);
    }
}
class Book extends Resource{
    String author;
    String isbn;
    Book(String title, String author, String isbn){
        super(title, "Book");
        this.author = author;
        this.isbn = isbn;
    }
    void displayBookInfo(){
        displayInfo();
        System.out.println("Author: "+author);
        System.out.println("ISBN: "+isbn);
    }
}
public class File {
    public static void main(String[] args) {
        
    }
}