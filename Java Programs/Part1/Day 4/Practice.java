public class Practice {
    public static void main(String[] args) {
        String n = "Shikhar";
        System.out.println(n.charAt(0));    // string.charAt(index)
        System.out.println(n+" Sharma");    // concatinating with + operator
        System.out.println("Hello".concat(" World"));   // concatinating with concat() method

        String s = "New";
        s.concat("World");  // no assignment hence only "New" will be printed
        System.out.println(s);

        String s1 = s.concat(" World");
        System.out.println(s1); // this time it will print "New World" since new memory is given

        // compareTo()
        String n2 = "Shikhar";
        if(n.compareToIgnoreCase(n2)==0){       // comapareTo() -> if same case for both strings
            System.out.println("Equal");
        }
        else{
            System.out.println("Not equal");
        }
        
        // indexOf
        System.out.println("Welcome".indexOf('m'));
        // ----------------------------------------------------------------------------- //
        // StringBuffer class

        // capacity()
        StringBuffer r = new StringBuffer("Java Lang");
        System.out.println("Capactiy of r: "+r.capacity());     // deafult capacity is 16
        
        // reverse()
        System.out.println("Reverse of Java Lang: " + r.reverse());
        
        // replace()
        StringBuffer r2 = new StringBuffer("abcdef");
        System.out.println(r2.replace(3, 5, "ghi"));

        // insert()
        System.out.println(r2.insert(4, " Python "));
        
        // delete charAt()
        r2.deleteCharAt(5);
        System.out.println(r2);
    }
}
