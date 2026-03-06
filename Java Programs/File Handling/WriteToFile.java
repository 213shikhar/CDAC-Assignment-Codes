import java.io.FileWriter;
public class WriteToFile {
    public static void main(String[] args) {
        try{
            FileWriter fwo = new FileWriter("eg.txt");
        }
        catch(Exception e){
            System.out.println("Error");
        }
    }
}
