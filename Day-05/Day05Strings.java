
public class Day05Strings {

    public static void main(String[] args) {

        // 1. String Declaration
        String message;

        // 2. String Initialization
        message = "Hello";

        // Declaration and Initialization together
        String language = "Java";

        // 3. Printing a String
        System.out.println("Message: " + message);
        System.out.println("Language: " + language);

        // 4. Accessing Characters using charAt()
        System.out.println("\nFirst Character: " + language.charAt(0));
        System.out.println("Third Character: " + language.charAt(2));

        // 5. Finding String Length
        System.out.println("\nString Length: " + language.length());

        // 6. String Concatenation
        String result = message + " " + language;
        System.out.println("\nConcatenated String: " + result);

        // 7. Comparing Strings using equals()
        String first = "Java";
        String second = "Java";

        System.out.println("\nAre Strings Equal? " + first.equals(second));

        // 8. Converting to Uppercase and Lowercase
        System.out.println("\nUppercase: " + language.toUpperCase()); //UpperCase
        System.out.println("Lowercase: " + language.toLowerCase());   //LowerCase
    }
}
