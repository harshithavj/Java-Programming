
public class Day09 {

    // Instance Variables
    String name;
    int age;
    String department;

    public static void main(String[] args) {

        // Creating First Object
        Day09 student1 = new Day09();

        student1.name = "Rahul";
        student1.age = 20;
        student1.department = "Computer Science";

        // Creating Second Object
        Day09 student2 = new Day09();   //Day09 is the class name and student2 is the object name
                                        //new keyword-creates an object, () is a constructor 
        student2.name = "Priya";
        student2.age = 21;
        student2.department = "Information Science";

        // Displaying First Object Details
        System.out.println("--- Student 1 Details ---");
        System.out.println("Name: " + student1.name);
        System.out.println("Age: " + student1.age);
        System.out.println("Department: " + student1.department);

        
        // Displaying Second Object Details
        System.out.println("\n--- Student 2 Details ---");
        System.out.println("Name: " + student2.name);
        System.out.println("Age: " + student2.age);
        System.out.println("Department: " + student2.department);
    }
}
