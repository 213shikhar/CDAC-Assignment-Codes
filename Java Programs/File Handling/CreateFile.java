import java.io.File;
public class CreateFile {
    public static void main(String[] args) {
        try{
            File fo = new File("eg.txt");
            if(fo.createNewFile()){
                System.out.println("New File Created! FileName: " + fo.getName());
            }
            else{
                System.out.println(fo.getName() + " Already exists");
            }
        }
        catch(Exception e){
            System.out.println("Error Occured");
        }
    }
}
