//Practical Java program to demonstrate the use of conditional statements in Java.
public class Conditional_Statements {
    public static void main(String[] args) {

        // 1. IF STATEMENT

        System.out.println("1. IF STATEMENT");
        int age = 20;
        if (age >= 18) {
            System.out.println("Eligible to vote");
        }


        // 2. IF-ELSE STATEMENT
        System.out.println("\n2. IF-ELSE STATEMENT");
        int number = 15;
        if (number % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }


    
        // 3. ELSE-IF LADDER
        System.out.println("\n3. ELSE-IF LADDER");
        int marks = 85;
        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 50) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }


      
        // 4. NESTED IF
        System.out.println("\n4. NESTED IF");
        int ageCheck = 22;
        boolean hasLicense = true;

        if (ageCheck >= 18) {
            if (hasLicense) {
                System.out.println("Eligible to drive");
            } else {
                System.out.println("License required");
            }
        } else {
            System.out.println("Not eligible to drive");
        }


    
        // 5. SWITCH STATEMENT
        System.out.println("\n5. SWITCH STATEMENT");
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Invalid Day");
        }



        // 6. NORMAL FOR LOOP
        System.out.println("\n6. FOR LOOP");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }


        
        // 7. ENHANCED FOR LOOP
        System.out.println("\n7. ENHANCED FOR LOOP");

        int[] numbers = {10, 20, 30, 40, 50};

        for (int num : numbers) {
            System.out.println(num);
        }


       
        // 8. WHILE LOOP
        System.out.println("\n8. WHILE LOOP");

        int i = 1;

        while (i <= 5) {
            System.out.println(i);
            i++;
        }


        
        // 9. DO-WHILE LOOP
        System.out.println("\n9. DO-WHILE LOOP");

        int j = 1;

        do {
            System.out.println(j);
            j++;
        } while (j <= 5);


      
        // 10. ARRAY SUM USING FOR LOOP
        System.out.println("\n10. ARRAY SUM");

        int sum = 0;

        for (int k = 0; k < numbers.length; k++) {
            sum += numbers[k];
        }

        System.out.println("Sum = " + sum);


    
        // 11. FIND MAXIMUM USING ENHANCED FOR LOOP

        System.out.println("\n11. MAXIMUM ELEMENT");

        int max = numbers[0];

        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Maximum = " + max);
    }
}



