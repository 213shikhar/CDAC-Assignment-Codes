import java.util.*;
import java.util.stream.*;
public class StreamsPrograms {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8 , 9, 10);
        List<String> str = Arrays.asList("Shikhar", "Devika", "Chetan", "Jayesh", "Abhinav");
        
        List <Integer> l = num.stream()
        .filter(n -> n % 2==0)
        .collect(Collectors.toList());
        System.out.println("Even numbers: "+l);

        List<Double> l2 = num.stream()
        .map(Math::sqrt)
        .collect(Collectors.toList());
        System.out.println("Square root: "+l2);

        System.out.println("Printing all elements with space.....");
        num.stream()
        .forEach(n->System.out.print(n+" "));

        List<Integer> numDuplicates = Arrays.asList(1, 2, 3, 3, 4, 5, 6, 2, 7, 4);
        List<Integer> l3 = numDuplicates.stream()
        .distinct()
        .collect(Collectors.toList());
        System.out.println("\nList without duplicates: "+l3);
        
        // first 3 elements
        System.out.println("Printing first 3 elements.....");
        num.stream()
        .limit(3)
        .forEach(n->System.out.print(n+" "));

        System.out.print("\nProduct of all numbers (reduce): ");
        int numProduct = num.stream()
        .reduce(1, (a, b)->a*b);
        System.out.println(numProduct);

        System.out.print("Checking if any num in list > 50 or not: ");
        boolean num50 = num.stream()
        .anyMatch(n->n>50);
        System.out.println(num50);

        // WORKING WITH STRINGS
        System.out.print("All names to uppercase and filter those starting with 'C': ");
        List<String> ls = str.stream()
        .map(String::toUpperCase)
        .filter(nm -> nm.startsWith("C"))
        .collect(Collectors.toList());
        System.out.println(ls);

        System.out.print("Number of names having more than 5 characters: ");
        long count = str.stream()
        .filter(nm->nm.length() > 5)
        .count();
        System.out.println(count);

        System.out.print("Sorted names: ");
        List<String> ls2 = str.stream()
        .sorted()
        .collect(Collectors.toList());
        System.out.println(ls2);
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Streams> java StreamsPrograms 
Even numbers: [2, 4, 6, 8, 10]
Square root: [1.0, 1.4142135623730951, 1.7320508075688772, 2.0, 2.23606797749979, 2.449489742783178, 2.6457513110645907, 2.8284271247461903, 3.0, 3.1622776601683795]
Printing all elements with space.....
1 2 3 4 5 6 7 8 9 10 
List without duplicates: [1, 2, 3, 4, 5, 6, 7]
Printing first 3 elements.....
1 2 3 
Product of all numbers (reduce): 3628800
Checking if any num in list > 50 or not: false
All names to uppercase and filter those starting with 'C': [CHETAN]
Number of names having more than 5 characters: 5
Sorted names: [Abhinav, Chetan, Devika, Jayesh, Shikhar] */