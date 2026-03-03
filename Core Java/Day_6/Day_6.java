package Day_6;
// import java.util.Scanner;

public class Day_6 {
  public static void main(String[] args) {

    // 1. WAJP to print and count all the numbers from 1 to 100 which are divisible by 7 or ends with 7.
    // int count = 0;

    // for (int i = 1; i <= 100; i++) {
    //     if (i % 7 == 0 || i % 10 == 7) {
    //         System.out.println(i);
    //         count++;
    //     }
    // }
    // System.out.println("Total count: " + count);

    // 2. WAJP to print all the factors of a number. (number itself excluded)
    // Ex: i/p: 28
    // o/p: 1, 2, 4, 7, 14

    // Scanner sc = new Scanner(System.in);
    // System.out.print("Enter a number: ");
    // int number = sc.nextInt();
    // int count = 0;
    // System.out.print("Factors of " + number + " are: ");

    // for (int i = 1; i <= number / 2; i++) {
    // if (number % i == 0) {
    // System.out.print(i + " ");
    // count++;
    // }
    // }
    // System.out.println("\nTotal factors (excluding itself): " + count);
    // sc.close();

    // 3. WAJP to print all the terms of Fibonacci series upto n. (Count from 0)
    // i/p: 7
    // o/p: 0 1 1 2 3 5 8 13

    // Scanner sc = new Scanner(System.in);

    // System.out.print("Enter an Integer: ");
    // int n = sc.nextInt();
    // int firstterm = 0;
    // int secondterm = 1;
    // int sum;
    // System.out.print("Fibo. Series: ");

    // for (int i = 0; i < n + 1; i++) {
    //     System.out.print(firstterm + " ");

    //     sum = firstterm + secondterm;
    //     firstterm = secondterm;
    //     secondterm = sum;
    // }

    // 3. WAJP to print sum of squares of all natural no's from 1 to 100
    // Scanner sc = new Scanner(System.in);
    // System.out.print("n = ");
    // int n = sc.nextInt();
    // int sum;

    // sum = (n * (n + 1) * ((2 * n) + 1)) / 6;

    // System.out.print("Sum = " + sum);

    // 4. WAJP to print sum of Cubes of all natural no's from 1 to 100
    // Scanner sc = new Scanner(System.in);
    // System.out.print("n = ");
    // int n = sc.nextInt();
    // int sum;

    // sum = (n * n * (n + 1) * (n + 1)) / 4;

    // System.out.print("Sum = " + sum);
    // sc.close();

    // // 5. WAJP to print sum of sqaures of all even no's from 1 to n
    // Scanner sc = new Scanner(System.in);
    // System.out.print("n = ");
    // int n = sc.nextInt();

    // // Formula for Sum of squares of first n even numbers: 
    // // [2n(n + 1)(2n + 1)] / 3

    // int sum = (2 * n * (n + 1) * (2 * n + 1)) / 3;

    // System.out.print("Sum = " + sum);
    // sc.close();

    // Methods
    System.out.print("Method Calling\n");
    sum();
    System.out.print("Method Called");

  }

  public static void sum() {
    int a = 10;
    int b = 20;
    int sum = a + b;

    System.out.println("Sum = " + sum);
  }
}
