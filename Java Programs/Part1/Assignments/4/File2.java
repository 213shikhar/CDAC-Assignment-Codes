// Write a function that counts and returns the number of vowels in the string.
public class File2 {
    public static void main(String[] args) {
        countVowels("shikhar");
    }
    static void countVowels(String s){
        int v=0;
        int c=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='a' ||  s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u'){
                v++;
            }
            else{
                c++;
            }
        }
        System.out.println("Number of vowels = "+v+" Number of consonents: "+c);
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Assignments\4> java File2      
Number of vowels = 2 Number of consonents: 5 */