import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Q1 {
    public static void main(String[] args) {
        int count = 0;
        try {
            // File f = new File("input.txt");
            Scanner sc = new Scanner(new File("input.txt"));
            while (sc.hasNextLine()) {
                String line = sc.nextLine().toLowerCase();
                for (char ch : line.toCharArray()) {
                    if ("aeiou".indexOf(ch) != -1) {
                        count++;
                    }
                }
            }
            sc.close();
            System.out.println("Total number of vowels: " + count);
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
    }
}