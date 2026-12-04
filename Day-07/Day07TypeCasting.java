
public class Day07TypeCasting {

    public static void main(String[] args) {

        // 1. Widening Casting (int to double)
        int number = 100;
        double doubleValue = number;

        System.out.println("Widening Casting:");
        System.out.println("Integer Value: " + number);
        System.out.println("Double Value: " + doubleValue);


        // 2. Narrowing Casting (double to int)
        double price = 99.99;
        int intValue = (int) price;

        System.out.println("\nNarrowing Casting:");
        System.out.println("Double Value: " + price);
        System.out.println("Integer Value: " + intValue);


        // 3. Integer to Float
        int marks = 85;
        float percentage = marks;

        System.out.println("\nInteger to Float:");
        System.out.println("Marks: " + marks);
        System.out.println("Percentage: " + percentage);


        // 4. Double to Integer
        double value = 45.75;
        int convertedValue = (int) value;

        System.out.println("\nDouble to Integer:");
        System.out.println("Original Value: " + value);
        System.out.println("Converted Value: " + convertedValue);


        // 5. Character to Integer
        char character = 'A';
        int numericValue = character;

        System.out.println("\nCharacter to Integer:");
        System.out.println("Character: " + character);
        System.out.println("Numeric Value: " + numericValue);


        // 6. Integer to Character
        int numberValue = 66;
        char convertedCharacter = (char) numberValue;

        System.out.println("\nInteger to Character:");
        System.out.println("Integer Value: " + numberValue);
        System.out.println("Character: " + convertedCharacter);
    }
}

