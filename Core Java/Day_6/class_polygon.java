// 2. Create a class polygon.
// create 4 methods inside it.
// areaOfRectangle(int, int)
// areaOfSquare(int)
// areaOfCircle(double)
// areaOfTriangle(int, int)
// Call these methods in main method.
package Day_6;

import java.util.Scanner;

public class class_polygon {
    public static void main(String[] args) {
        System.out.println("Choose a shape to calculate area:");
        System.out.println("1. Rectangle");
        System.out.println("2. Square");
        System.out.println("3. Circle");
        System.out.println("4. Triangle");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your choice (1-4): ");
        int shape = sc.nextInt();

        switch (shape) {
        case 1: {
            System.out.println("Enter length and breadth of rectangle:");
            int length = sc.nextInt();
            int breadth = sc.nextInt();
            areaOfRectangle(length, breadth);
            break;
        }
        case 2: {
            System.out.println("Enter side of square:");
            int side = sc.nextInt();
            areaOfSquare(side);
            break;
        }
        case 3: {
            System.out.println("Enter radius of circle:");
            double radius = sc.nextDouble();
            areaOfCircle(radius);
            break;
        }
        case 4: {
            System.out.println("Enter base and height of triangle:");
            int base = sc.nextInt();
            int height = sc.nextInt();
            areaOfTriangle(base, height);
            break;
        }
        default: {
            System.out.println("Invalid choice");
            break;
        }
        }
        sc.close();
    }

    public static void areaOfRectangle(int length, int breadth) {
        System.out.println("Area of Rectangle: " + length * breadth);
    }

    public static void areaOfSquare(int side) {
        System.out.println("Area of Square: " + side * side);
    }

    public static void areaOfCircle(double radius) {
        System.out.println("Area of Circle: " + 3.14 * radius * radius);
    }

    public static void areaOfTriangle(int base, int height) {
        System.out.println("Area of Triangle: " + 0.5 * base * height);
    }

}