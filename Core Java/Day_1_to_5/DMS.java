// import java.util.Scanner;

public class DMS {
	public static void main(String[] args) {
		/*
		 * int age = 19;
		 * if (age >= 18)
		 * System.out.println("You can vote");
		 * else
		 * System.out.println("You can't vote");
		 */

		// System.out.println("---------if else if----------");
		// Scanner sc = new Scanner(System.in);

		// System.out.println("Enter Name");
		// String name = sc.nextLine();

		// System.out.println("Enter Age");
		// int age = sc.nextInt();

		// System.out.println("Name:" + name);
		// System.out.println("Age:" + age);

		// Scanner sc = new Scanner(System.in);
		// System.out.println("Enter Marks: ");
		// int marks = sc.nextInt();

		// if (marks >= 60 && marks <= 100)
		// System.out.println("1st Division");
		// else if (marks >= 45 && marks < 60)
		// System.out.println("2nd Division");
		// else if (marks >= 33 && marks < 45)
		// System.out.println("3rd Division");
		// else if (marks < 33 && marks >= 0)
		// System.out.println("Fail");

		// Scanner sc = new Scanner(System.in);

		// System.out.println("-------Nested Else---------");
		// System.out.println("Enter Age");
		// int age = sc.nextInt();
		// System.out.println("Enter Weight");
		// int weight = sc.nextInt();

		// if (age >= 18) {
		// if (weight > 45)
		// System.out.println("You can donate the blood");
		// else
		// System.out.println("Nike Blood ledu nuvvu em istavv");
		// }
		// else
		// System.out.println("Mundu pedda avvu ra pilla puvva");

		// Example Program for switch case statement
		// Scanner sc = new Scanner(System.in);

		// System.out.println("Enter any no b/w 1 to 4");
		// int n = sc.nextInt();

		// switch(n) {
		// case 1: {
		// System.out.println("You Entered 1");
		// break;
		// }
		// case 2: {
		// System.out.println("You Entered 2");
		// break;
		// }
		// case 3: {
		// System.out.println("You Entered 3");
		// break;
		// }
		// case 4: {
		// System.out.println("You Entered 4");
		// break;
		// }
		// default: {
		// System.out.println("Mind unda ra errupuvva sarriga chaduvu");
		// }
		// }

		// Checking Your Details
		// Scanner sc = new Scanner(System.in);

		// System.out.println("Which Degree are u from:");
		// String degree = sc.nextLine();
		// System.out.println("Which Stream are u from:");
		// String stream = sc.nextLine();
		// System.out.println("What Skills do u have (Java?):");
		// String skills = sc.nextLine();

		// if (degree.equalsIgnoreCase("B.Tech")){
		// if (stream.equalsIgnoreCase("IT")) {
		// if (skills.equalsIgnoreCase("Java")) {
		// System.out.println("Aitey niku Ragi Java cheyatam vachu!");
		// }
		// else
		// System.out.println("Chaduko bro!!");
		// }
		// else
		// System.out.println("Em cheyamantav ippudu");
		// }
		// else
		// System.out.println("Dobbeyi ikkada nundi");

		// Calculator Program using Scanner
		// Scanner sc = new Scanner(System.in);

		// System.out.println("Enter first number:");
		// double a = sc.nextDouble();

		// System.out.println("Enter second number:");
		// double b = sc.nextDouble();

		// sc.nextLine(); // clear buffer

		// System.out.println("Enter operation (+, -, *, /):");
		// String op = sc.nextLine();

		// if (op.equals("+")) {
		// System.out.println("Result: " + (a + b));
		// }
		// else if (op.equals("-")) {
		// System.out.println("Result: " + (a - b));
		// }
		// else if (op.equals("*")) {
		// System.out.println("Result: " + (a * b));
		// }
		// else if (op.equals("/")) {
		// if (b != 0) {
		// System.out.println("Result: " + (a / b));
		// } else {
		// System.out.println("Division by zero not allowed");
		// }
		// }
		// else
		// System.out.println("Invalid operator");

		// WAJP to check and print the given number is an even number or not
		// Scanner sc = new Scanner(System.in);

		// System.out.println("Enter any Number:");
		// int num = sc.nextInt();

		// if (num % 2 == 0)
		// System.out.println(num + " is an Even No");
		// else
		// System.out.println(num + " is an Odd No");

		// WAJP to check whether the three sides of traingle is valid or not

		// Scanner sc = new Scanner(System.in);

		// System.out.println("Enter first side:");
		// int a = sc.nextInt();

		// System.out.println("Enter second side:");
		// int b = sc.nextInt();

		// System.out.println("Enter third side:");
		// int c = sc.nextInt();

		// if (a + b > c && a + c > b && b + c > a) {
		// System.out.println("Valid Triangle");
		// } else {
		// System.out.println("Not a Valid Triangle");
		// }

		// WAJP to check whether the given character is an upper case alphabet or not
		// Scanner sc = new Scanner(System.in);

		// System.out.println("Enter a character:");
		// char ch = sc.next().charAt(0);
		// int c = (int) ch;

		// if (c >= 65 && ch <= 90) // [or] if (ch >= 'A' && ch <= 'Z')
		// System.out.println("Entered character is Capital Letter");
		// else
		// System.out.println("Entered character is Not Capital Letter");

		int x = 12;
		x = x++;
		x = x++;
		x = x++;
		// x = ++x;
		x = x++;
		System.out.println(x);
	}
}