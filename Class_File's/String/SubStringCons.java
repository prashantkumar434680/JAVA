public class SubStringCons {
    public static void main(String[] args) {
        // byte ascii[] = {65, 66, 67, 68, 69, 70, 71, 72, 73};
        // String s1 = new String(ascii); // "ABCDEFGHI"
        // String s2 = new String(ascii, 3, 3); // "DEF"
        
        // System.err.println("Before reassignment:");
        // System.err.println("s1: " + s1); // ABCDEFGHI
        // System.err.println("s2: " + s2); // DEF
        
        // s2 = s1; // Reassign reference
        
        // System.err.println("After reassignment:");
        // System.err.println("s1: " + s1); // ABCDEFGHI
        // System.err.println("s2: " + s2); // ABCDEFGHI
        
        // // Try to "modify" s1
        // // s1 = s1.substring(1, 4); // Creates new string "BCD"
        // s1 = s1.substring(2,4);
        // System.err.println("After substring:");
        // System.err.println("s1: " + s1.length()); // BCD
        // System.err.println("s2: " + s2.length()); // ABCDEFGHI (unchanged)


        // String original = "Hello";
        // System.out.println("Original string: " + original);

        // // Attempt to "change" the string by calling a method
        // // original.toUpperCase(); // This looks like it should change the string
        // original.toUpperCase();
        // System.out.println("After toUpperCase(): " + original);

        // // Another attempt using replace
        // original.replace('H', 'J'); // This looks like it should replace 'H' with 'J'
        // System.out.println("After replace(): " + original);

        // // Correct way: Assign the result to see the change
        // String modified = original.toUpperCase();
        // System.out.println("New string after toUpperCase(): " + modified.length());
        // System.out.println("Original string still: " + original.length());

        // StringBuffer s01 = new StringBuffer("Hello Prashant Choudhary.");
        // StringBuilder s02 = new StringBuilder("Hello Dheeraj Choudhary what are you doing here.");

        // System.err.println("s01 is: "+s01.length());
        // System.err.println("s02 is: "+s02.length());



        // String s1 = "Hello";
        // String s2 = "Hello";

        // String s3 = new String("Hello");
        // System.out.println(s1==s2);
        // System.out.println(s1==s3);


        // String literals = "Hello";
        // StringBuffer s1 = new StringBuffer("Hello");
        // String frombuffer = new String(s1);

        // System.out.println(literals == "Hello");
        // System.err.println(literals == frombuffer);
        // System.err.println(literals.equals(frombuffer));

        Object obj = new Object();
        System.err.println(obj.toString());
    }
}