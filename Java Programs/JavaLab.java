class Resource {
    public static int totalResourcesCreated = 0;
    public final int MAX_CHECKOUT_DAYS = 14;
    String title;
    String resourceType;
    public Resource(String title, String resourceType) {
        this.title = title;
        this.resourceType = resourceType;
        totalResourcesCreated++;
    }
    public boolean isOverdue(int daysPassed) {
        boolean loanExceeded = daysPassed > MAX_CHECKOUT_DAYS;
        return loanExceeded;
    }

    // Display details
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Type: " + resourceType);
        System.out.println("Max Checkout Days: " + MAX_CHECKOUT_DAYS);
    }
}

class Book extends Resource {
    String author;
    String isbn;
    public Book(String title, String author, String isbn) {
        super(title, "Book");
        this.author = author;
        this.isbn = isbn;
    }
    public void displayBookInfo() {
        displayInfo();
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
    }
}

// Test Class
public class JavaLab {
    public static void main(String[] args) {
        Resource r1 = new Resource("Digital Archive", "E-Resource");
        Book b1 = new Book("The Alchemist", "Paulo Coelho", "ISBN-12345");
        r1.displayInfo();
        b1.displayBookInfo();
        int daysPassed = 16;
        System.out.println("\nIs the book overdue after " + daysPassed + " days? " + b1.isOverdue(daysPassed));
        System.out.println("\nTotal Resources Created: " + Resource.totalResourcesCreated);
    }
}
/*PS C:\Users\HP\Desktop> java JavaLab
Title: Digital Archive
Type: E-Resource
Max Checkout Days: 14
Title: The Alchemist
Type: Book
Max Checkout Days: 14
Author: Paulo Coelho
ISBN: ISBN-12345

Is the book overdue after 16 days? true

Total Resources Created: 2 */