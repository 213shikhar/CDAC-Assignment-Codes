import java.io.File;
public class Q5 {
    public static void main(String[] args) {
        File dir = new File("C://Users//shikh//Desktop//CDAC");
        File[] files = dir.listFiles();
        if (files != null) {
            System.out.println("Files in directory:");
            for (File f : files) {
                System.out.println(f.getName());
            }
        } else {
            System.out.println("Directory not found or empty!");
        }
    }
}
