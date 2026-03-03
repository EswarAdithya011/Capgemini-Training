package Day_6;

public class Day_6_Methods {

    public static void main(String[] args) {

        // Method Calling
        System.out.println("Method Calling");

        sum(); // method without parameters and without return value

        //int result = add(30, 1); // method with parameters and return value
        System.out.println(add(30, 1));
        // System.out.println("Returned value = " + result);

        System.out.println("Method Called");
    }

    // Method without parameters and without return value
    public static void sum() {
        int a = 10;
        int b = 20;
        int sum = a + b;

        System.out.println("Sum = " + sum);
    }

    // Method with parameters and return value
    public static int add(int a, int b) {
        int sum = a + b;
        System.out.println("Sum = " + sum);
        return 2000;
    }
}
