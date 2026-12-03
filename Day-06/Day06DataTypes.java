
public class Day06DataTypes {

    public static void main(String[] args) {

        //Primitive Data Types: used to store simple values and the basic built-in data types in Java
        // 1. Integer Data Types
        byte age = 20;
        short year = 2026;
        int salary = 45000;
        long population = 8000000000L;

        System.out.println("BYTE: " + age);
        System.out.println("SHORT: " + year);
        System.out.println("INT: " + salary);
        System.out.println("LONG: " + population);

        // 2. Floating-Point Data Types
        float percentage = 85.5f;
        double price = 999.99;

        System.out.println("\nFLOAT: " + percentage);
        System.out.println("DOUBLE: " + price);

        // 3. Character Data Type
        char grade = 'A';

        System.out.println("\nCHAR: " + grade);

        // 4. Boolean Data Type
        boolean isJavaEasy = true;

        System.out.println("BOOLEAN: " + isJavaEasy);

        // 5. Non-Primitive Data Types: used to store references to objects

        // String
        String language = "Java";

        System.out.println("\nSTRING: " + language);

        // Array
        int[] numbers = {10, 20, 30};

        System.out.println("ARRAY ELEMENTS:");

        for (int number : numbers) {
            System.out.println(number);
        }
    }
}

