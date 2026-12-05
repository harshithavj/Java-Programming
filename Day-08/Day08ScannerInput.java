
import java.util.Scanner;

public class Day08ScannerInput {

    public static void main(String[] args) {

        // Creating Scanner Object
        Scanner sc = new Scanner(System.in);

        // 1. Integer Input
        System.out.print("Enter your Semester: ");
        int sem = sc.nextInt();

        // 2. Float Input
        System.out.print("Enter your percentage: ");
        float percentage = sc.nextFloat();

        // 3. Double Input
        System.out.print("Enter your CGPA: ");
        double cgpa = sc.nextDouble();

        // 4. String Input using next()
        System.out.print("Enter your name: ");
        String name = sc.next();

        // 5. Clear the remaining newline
        sc.nextLine();

        // 6. String Input using nextLine()
        System.out.print("Enter your college name: ");
        String clgname = sc.nextLine();

        // 7. Boolean Input - true or false
        System.out.print("Are you learning Java? ");     
        boolean learning = sc.nextBoolean();

        // Displaying all values
        System.out.println("\n--- Entered Details ---");

        System.out.println("Semester: " + sem);
        System.out.println("Percentage: " + percentage);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Student Name: " + name);
        System.out.println("College Name: " + clgname);
        System.out.println("Learning Java: " + learning);

        // Closing Scanner
        sc.close();
    }
}
