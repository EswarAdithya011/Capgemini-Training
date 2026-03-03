// import java.util.Scanner;

public class Day_5 {
	public static void main(String[] args) {

		// 1. Check

		// if age is above 20, he can drive car

		// if age is above 18, he can ride bike

		// if age is above 16, he can ride scooty

		/* Scanner sc = new Scanner(System.in);
		
		int age = sc.nextInt();
		
		if (age > 20)
			System.out.println("he can ride scooty");
		if (age > 18)
			System.out.println("he can ride bike");
		if (age > 20)
			System.out.println("he can drive car"); 
		*/

		// 2. Design a program for grading system

		// if marks in above 90 - A+

		// if marks is above 80 - A

		// if marks is above 70 - B+

		// if marks is above 60 - B

		// if marks is above 50 - C+

		// if marks is above 40 - C

		// otherwise fail..

		// Scanner sc = new Scanner(System.in);
		// System.out.println("Enter Marks: ");
		// int marks = sc.nextInt();

		// if (marks > 90)
		// System.out.println("You Got A+ Grade");
		// else if (marks > 80 && marks <= 90)
		// System.out.println("You Got A Grade");
		// else if (marks > 70 && marks <= 80)
		// System.out.println("You Got B+ Grade");
		// else if (marks > 60 && marks <= 70)
		// System.out.println("You Got B Grade");
		// else if (marks > 50 && marks <= 60)
		// System.out.println("You Got C+ Grade");
		// else if (marks > 40 && marks <= 50)
		// System.out.println("You Got C Grade");
		// else
		// System.out.println("Chaduko mundu!");

		// 3. take a variable day

		// if day is monday eat biryani

		// if day is tuesday eat burger

		// if day is Wednesday eat samosa

		// if day is Thursday eat Pizza

		// if day is Friday eat Momo

		// if day is Saturday eat Bread Pakoda

		// if day is SUnday eat Chowmin

		/* Scanner sc = new Scanner(System.in);
		String day = sc.nextLine();
		
		switch (day.toLowerCase()) {
			case "monday":
				System.out.println("Biriyani Day");
				break;
			case "tuesday":
				System.out.println("Burger Day");
				break;
			case "wednesday":
				System.out.println("Samosa Day");
				break;
			case "thursday":
				System.out.println("Pizza Day");
				break;
			case "friday":
				System.out.println("Momo Day");
				break;
			case "saturday":
				System.out.println("Bread Pakoda Day");
				break;
			case "sunday":
				System.out.println("Chowmin Day");
				break;
			default:
				System.out.println("Today is Fasting, No food");
		} */

		// 4. Take values of length and breadth of a rectangle and check if it is square or not.
		/* Scanner sc = new Scanner(System.in);
		System.out.println("Enter length: ");
		int length = sc.nextInt();
		System.out.println("Enter breadth: ");
		int breadth = sc.nextInt();
		
		if (length == breadth) {
			System.out.println("It is a square");
		} else {
			System.out.println("It is not a square");
		} */

		// 5. Take two int values and print greatest among them.
		// Scanner sc = new Scanner(System.in);
		// System.out.println("Enter first number: ");
		// int num1 = sc.nextInt();
		// System.out.println("Enter second number: ");
		// int num2 = sc.nextInt();

		// if (num1 > num2) {
		// 	System.out.println(num1 + " is greatest");
		// } else if (num2 > num1) {
		// 	System.out.println(num2 + " is greatest");
		// } else {
		// 	System.out.println("Both numbers are equal");
		// }

		// 6. A shop will give discount of 108 , if bill is more than 1000.
		// Ask user for quantity of t—shirt.
		// Let, one t—shirt will cost 200.
		// Calculate and print total cost for user.

		// Scanner sc = new Scanner(System.in);
		// System.out.println("Enter quantity of t-shirt: ");
		// int qty = sc.nextInt();
		// int costPerShirt = 200;
		// int totalCost = qty * costPerShirt;

		// if (totalCost > 1000) {
		// totalCost = totalCost - 108;
		// System.out.println("You got a discount of 108");
		// } else {
		// System.out.println("No discount applied");
		// }
		// System.out.println("Total cost is: " + totalCost);

		// System.out.println("Thank you for shopping!");

		// 7. A company decided to give bonus of 5% to employee if his/her year of service is more than 5 years. Ask user for their salary and year of service and print the net bonus amount.

		// Scanner sc = new Scanner(System.in);

		// System.out.println("Enter your years of service: ");
		// int YearsOfService = sc.nextInt();
		// System.out.println("Enter Your Salary: ");
		// float Salaryamount = sc.nextFloat();

		// double BonusAmount = 0;

		// if (YearsOfService > 5) {
		// BonusAmount = Salaryamount * 0.05;
		// System.out.println("Congrats!! You got Bonus of " + BonusAmount + "/-");
		// } else
		// System.out.println("You are not eligible for bonus");

		// 8. Take age of 3 people by user and determine oldest and youngest among them.

		// Scanner sc = new Scanner(System.in);
		// System.out.println("Enter age of first person: ");
		// int age1 = sc.nextInt();
		// System.out.println("Enter age of second person: ");
		// int age2 = sc.nextInt();
		// System.out.println("Enter age of third person: ");
		// int age3 = sc.nextInt();

		// int oldest = age1;
		// if (age2 > oldest) {
		// 	oldest = age2;
		// }
		// if (age3 > oldest) {
		// 	oldest = age3;
		// }
		// int youngest = age1;
		// if (age2 < youngest) {
		// 	youngest = age2;
		// }
		// if (age3 < youngest) {
		// 	youngest = age3;
		// }

		// System.out.println("Oldest person is " + oldest);
		// System.out.println("Youngest person is " + youngest);

		// 9. A student will not be allowed to sit in exam if his/her attendence is less than 75%.
		// Take following Number of classes held, Number of classes attended. And print percentage of class attended Is student is allowed to sit in exam or not.

		// Scanner sc = new Scanner(System.in);

		// System.out.println("Enter number of classes held: ");
		// int classesHeld = sc.nextInt();
		// System.out.println("Enter number of classes attended: ");
		// int classesAttended = sc.nextInt();

		// double attendancePercentage = (classesAttended / (double)classesHeld) * 100;
		// System.out.println("Attendance Percentage: " + attendancePercentage + "%");

		// if (attendancePercentage < 75) {
		// 	System.out.println("You are not allowed to sit in exam");
		// } else {
		// 	System.out.println("You are allowed to sit in exam");
		// }

		// 10. Write a program to check whether a entered character is lowercase (a to z ) or uppercase ( A to Z ).

		// Scanner sc = new Scanner(System.in);
		// System.out.println("Enter a character: ");
		// char ch = sc.next().charAt(0);

		// if (ch >= 'a' && ch <= 'z') {
		// 	System.out.println(ch + " is a lowercase letter.");
		// } else if (ch >= 'A' && ch <= 'Z') {
		// 	System.out.println(ch + " is an uppercase letter.");
		// } else {
		// 	System.out.println(ch + " is not an alphabet letter.");
		// }

		// 11. Ask user to enter age, sex (M or F ) , marital status (Y or N ) and then using following rules print their place of service.
		// if employee is female, then she will work only in urban areas .
		// if employee is a male and age is in between 20 to 40 then he may work in
		// anywhere
		// if employee is male and age is in between 40 to 60 then he will work in
		// urban areas only .
		// And any other input of age should print "ERROR"

		// Scanner sc = new Scanner(System.in);
		// System.out.println("Enter age: ");
		// int age = sc.nextInt();
		// System.out.println("Enter sex (M/F): ");
		// char sex = sc.next().charAt(0);
		// System.out.println("Enter marital status (Y/N): ");
		// char maritalStatus = sc.next().charAt(0);

		// if (sex == 'F' || sex == 'f') {
		// 	System.out.println("She will work only in urban areas.");
		// } else if (sex == 'M' || sex == 'm') {
		// 	if (age >= 20 && age <= 40) {
		// 		System.out.println("He may work anywhere.");
		// 	} else if (age > 40 && age <= 60) {
		// 		System.out.println("He will work in urban areas only.");
		// 	} else {
		// 		System.out.println("ERROR: Invalid age input.");
		// 	}
		// } else {
		// 	System.out.println("ERROR: Invalid sex input.");
		// }

		// For Loop Example
		// int i = 1;
		// for (System.out.println("Hello");; System.out.println("Hello")) {
		// 	System.out.println(i);
		// }

		// 11. WAJP to print factorial and ask user in end to press Y/y to continue or any ohter key to exit.

		// Scanner sc = new Scanner(System.in);
		// char ch;

		// do {
		// 	System.out.println("Enter a number to find its factorial: ");

		// 	int num = sc.nextInt();
		// 	int factorial = 1;

		// 	for (int i = 1; i <= num; i++) {
		// 		factorial *= i;
		// 	}

		// 	System.out.println("Factorial of " + num + " is: " + factorial);
		// 	System.out.println("Press Y/y to continue or any other key to exit: ");

		// 	ch = sc.next().charAt(0);
		// } while (ch == 'Y' || ch == 'y');

		// 12. WAJP to print power of a and b and ask user in end to press Y/y to continue or any other key to exit.

		// Scanner sc = new Scanner(System.in);
		// char ch;

		// do {
		// 	System.out.println("Enter the Base(a): ");
		// 	int a = sc.nextInt();
		// 	System.out.println("Enter the Power(b): ");
		// 	int b = sc.nextInt();

		// 	double power = Math.pow(a, b);

		// 	System.out.println("Power of " + a + " and " + b + " is " + power);

		// 	System.out.println("Press Y/y to continue or any other key to exit: ");
		// 	ch = sc.next().charAt(0);

		// } while (ch == 'Y' || ch == 'y');

		// 13. WAJP to keep taking input from the user until they enter a negative number. When -ve number or zero is entered then print sum of all +ve numbers entered.

		// Scanner sc = new Scanner(System.in);
		// int sum = 0;

		// while (true) {
		// System.out.print("Enter No(If it is -ve I will stop asking U):");
		// int num = sc.nextInt();

		// if (num > 0)
		// sum += num;
		// else {
		// System.out.println("Sum = " + sum);
		// break;
		// }

		// }

		// 14. Keep Asking for Input Until Sum Exceeds 100. Continuosly take mumbers as input from the user until their sum exceeds 100 using a do-while loop and then print how many numbers were entered to get sum 100.

		// Scanner sc = new Scanner(System.in);
		// int sum = 0;
		// int count = 0;

		// while (sum <= 100) {
		// System.out.println("Enter No: ");
		// int num = sc.nextInt();

		// count++;
		// sum += num;
		// }
		// System.out.println("Total " + count + "numbers were entered");

		// 15. Simple Password Validation System:
		// Keep Asking for a password until the user enters the correct one, with a limit of 3 attempts.

		// Scanner sc = new Scanner(System.in);
		// int attempts = 3;
		// String corr_password = "Telidhu";

		// for (int i = 0; i < attempts; i++){
		// System.out.print("Enter password(" + (attempts - i) + " Attempts left): ");
		// String password = sc.next();

		// if (password.equals(corr_password)){
		// System.out.println("Password is Correct");
		// break;
		// }
		// else
		// System.out.println("Password is Incorrect");
		// }

		// 16. WAJP to find whether a no is prime or not
		// Scanner sc = new Scanner(System.in);

		// System.out.print("Enter a number: ");
		// int num = sc.nextInt();
		// double sqrt_num = Math.sqrt(num);
		// boolean prime = true;

		// if (num > 1) {
		// 	for (int i = 2; i <= sqrt_num; i++) {
		// 		if (num % i == 0)
		// 			prime = false;
		// 	}
		// } else
		// 	prime = false;

		// if (prime == true)
		// 	System.out.println(num + " is a prime number");
		// else
		// 	System.out.println(num + " is not a prime number");
	}
}
