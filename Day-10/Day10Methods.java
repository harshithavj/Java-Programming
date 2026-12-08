
public class Day10Methods {

    // 1. Without Parameters and Without Return Value
    void display() {
        System.out.println("Welcome to Java");
    }

    // 2. With Parameters and Without Return Value
    void add(int a, int b) {
        int sum = a + b;
        System.out.println("Sum: " + sum);
    }

    // 3. Without Parameters and With Return Value
    int getNumber() {
        return 100;
    }

    // 4. With Parameters and With Return Value
    int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        // Creating Object
        Day10Methods obj = new Day10Methods();

        // Calling First Method
        obj.display();

        // Calling Second Method
        obj.add(10, 20);

        // Calling Third Method
        int number = obj.getNumber();
        System.out.println("Returned Number: " + number);

        // Calling Fourth Method
        int result = obj.multiply(5, 4);
        System.out.println("Multiplication: " + result);
    }
}
