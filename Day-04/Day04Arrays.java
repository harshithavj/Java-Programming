
public class Day04Arrays {

    public static void main(String[] args) {

        // 1. Array Declaration
        int[] numbers;

        // 2. Array Initialization
        numbers = new int[]{10, 20, 30, 40, 50};

        // Declaration and initialization together
        int[] marks = {85, 90, 75, 95, 80};

        // 3. Accessing Array Elements
        System.out.println("First Element: " + numbers[0]);
        System.out.println("Third Element: " + numbers[2]);
        System.out.println("Last Element: " + numbers[numbers.length - 1]);

        // 4. Updating Array Elements
        numbers[1] = 25;

        System.out.println("\nAfter Updating:");
        System.out.println("Second Element: " + numbers[1]);

        // 5. Traversal using for loop
        System.out.println("\nTraversing using for loop:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }

        // 6. Traversal using enhanced for loop
        System.out.println("\nTraversing using enhanced for loop:");

        for (int value : marks) {
            System.out.println(value);
        }

    }
}
