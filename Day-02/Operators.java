
public class Operators{

    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // 1. Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));
        System.out.println();

        // 2. Relational Operators
        System.out.println("Equal: " + (a == b));
        System.out.println("Greater: " + (a > b));
        System.out.println("Not Equal: " + (a != b));
        System.out.println();

        // 3. Logical Operators
        System.out.println("AND: " + (a > 10 && b < 20));
        System.out.println("OR: " + (a < 10 || b < 20));
        System.out.println("NOT: " + !(a > b));
        System.out.println();

        // 4. Assignment Operators
        int c = 10;
        c += 5;
        System.out.println("After += : " + c);
        System.out.println();

        // 5. Unary Operators
        int x = 5;
        System.out.println("Pre-increment: " + (++x));
        System.out.println("Post-increment: " + (x++));
        System.out.println("After post-increment: " + x);
        System.out.println();

        // 6. Bitwise Operators
        System.out.println("Bitwise AND: " + (a & b));
        System.out.println("Bitwise OR: " + (a | b));
        System.out.println("Bitwise XOR: " + (a ^ b));
        System.out.println();

        // 7. Shift Operators
        System.out.println("Left Shift: " + (a << 1));
        System.out.println("Right Shift: " + (a >> 1));
        System.out.println();

        // 8. Ternary Operator
        int max = (a > b) ? a : b;
        System.out.println("Maximum using ternary operator: " + max);
        System.out.println();

        //9.Pre-Increment and Post-Increment
        System.out.println("Pre-increment: " + (++a));
        System.out.println("Value after pre-increment: " + a);
        System.out.println("Post-increment: " + (a++));
        System.out.println("Value after post-increment: " + a);
        System.out.println();

        //10. Pre-Decrement and Post-Decrement
        System.out.println("Pre-decrement: " + (--b));
        System.out.println("Value after pre-decrement: " + b);
        System.out.println("Post-decrement: " + (b--));
        System.out.println("Value after post-decrement: " + b);
    }
}
