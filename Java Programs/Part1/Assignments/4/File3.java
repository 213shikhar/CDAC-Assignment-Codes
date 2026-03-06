import java.util.Scanner;
public class File3 {
    public static void main(String[] args) {

    }
    static void upper(String s){
        System.out.println(s.toUpperCase());
    }

    static void lower(String s){
        System.out.println(s.toLowerCase());
    }

    static void charByChar(String s){
        for(int i=0; i<s.length(); i++){
            System.out.println(s.charAt(i));
        }
    }

    static void countParticularChar(String s){
        int charCount=0;
        Scanner sc = new Scanner(System.in);
        char c = sc.next().charAt(0);   // to read char input
        for(int i=0; i<s.length(); i++){
            if (s.charAt(i) == c){
                charCount++;
            }
        }
        System.out.println("Your char "+c+" appeared "+charCount+" times");
        sc.close();
    }

    static void conCat(String s1, String s2){
        System.out.println("Strings after concatinating: "+s1+s2);
    }

    static void strLen(String s){
        System.out.println("Length of string: "+s.length());
    }

    static void checkPalindrome(String s){
        // code the logic
    }

    static void repStr(String s){
        Scanner sc = new Scanner(System.in);
        System.out.println("Character to replace with: ");
        char uc = sc.next().charAt(0);
        System.out.println("Character you want to replace: ");
        char rc = sc.next().charAt(0);
        s.replace(rc, uc);
        System.out.println("String after replacement: "+s);
        sc.close();
    }
}