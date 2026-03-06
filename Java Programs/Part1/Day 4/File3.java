// Check if string contains valid number example
public class File3 {
    public static void main(String[] args) {
        String s1 = "1233";
        String s2 = "-43";
        String s3 = "12.34";
        String s4 = "abc123";

        System.out.println(s1 + " is "+ isNum(s1));
        System.out.println(s2 + " is "+ isNum(s2));
        System.out.println(s3 + " is "+ isNum(s3));
        System.out.println(s4 + " is "+ isNum(s4));
        
    }
    public static boolean isNum(String s){
            try{
                Double.parseDouble(s);
                return true;
            }
            catch(NumberFormatException e){
                return false;
            }
        }
}
