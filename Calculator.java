import java.util.Scanner;

public class Calculator {

    // Addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Division
    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return 0;
        }
        return a / b;
    }

    // Modulus
    public static double modulus(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot perform modulus by zero!");
            return 0;
        }
        return a % b;
    }

    //Square
    public static double square(double a){
        return a*a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==============================");
            System.out.println("      JAVA CALCULATOR");
            System.out.println("==============================");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("6. Square");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            if (choice >= 1 && choice <= 6) {

                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();

                double num2=0;
                if(choice!=6){
                    System.out.println("Enter second number:");
                    num2=sc.nextDouble();
                }

                switch (choice) {

                    case 1:
                        System.out.println("Result = " + add(num1, num2));
                        break;

                    case 2:
                        System.out.println("Result = " + subtract(num1, num2));
                        break;

                    case 3:
                        System.out.println("Result = " + multiply(num1, num2));
                        break;

                    case 4:
                        System.out.println("Result = " + divide(num1, num2));
                        break;

                    case 5:
                        System.out.println("Result = " + modulus(num1, num2));
                        break;

                    case 6:
                        System.out.println("Result = " + square(num1));
                        break;
                }

            } else if (choice == 7) {
                System.out.println("Thank you for using the Calculator!");
            } else {
                System.out.println("Invalid Choice! Please try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}