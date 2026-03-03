package Day_6;

import java.util.Scanner;

public class Day_6_class_calculator {

    // 1. Create a class calculator, which has 6 methods, all of them accepts two data and print the result. 
    // add, sub, pro, div, mod, remainder, discount
    // Call these methods in main method.
    // inside switch case
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 2 numbers:");
        float a = sc.nextFloat();
        float b = sc.nextFloat();

        System.out.println("Enter operator (+, -, *, /, %, d):");
        char op = sc.next().charAt(0);

        switch (op) {
        case '+':
            add(a, b);
            break;

        case '-':
            sub(a, b);
            break;

        case '*':
            pro(a, b);
            break;

        case '/':
            if (b != 0)
                div(a, b);
            else
                System.out.println("Division by zero not allowed");
            break;

        case '%':
            remainder(a, b);
            break;

        case 'd':
            discount(a, b);
            break;

        default:
            System.out.println("Invalid operator");
        }

        sc.close();
    }

    public static void add(float a, float b) {
        System.out.println("Addition: " + (a + b));
    }

    public static void sub(float a, float b) {
        System.out.println("Subtraction: " + (a - b));
    }

    public static void pro(float a, float b) {
        System.out.println("Product: " + (a * b));
    }

    public static void div(float a, float b) {
        System.out.println("Division: " + (a / b));
    }

    public static void remainder(float a, float b) {
        System.out.println("Remainder: " + (a % b));
    }

    public static void discount(float a, float b) {
        System.out.println("Discounted Price: " + (a - (a * b) / 100));
    }
}
