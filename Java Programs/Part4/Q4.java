import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Q4 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("data.csv"));
            System.out.printf("%-15s %-15s %-15s\n", "Name", "Age", "City");
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(","); // split by comma
                System.out.printf("%-15s %-15s %-15s\n", parts[0], parts[1], parts[2]);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("CSV file not found!");
        }
    }
}