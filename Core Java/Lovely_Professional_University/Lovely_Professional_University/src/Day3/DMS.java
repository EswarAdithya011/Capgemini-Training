package Day3;

import java.util.Scanner;

public class DMS {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
//	simple if
//	if else
//	if else if/else if ladder
//	nested if
//	switch
		System.out.println("------Simple if------");
//		int age=19;
//		if(age>=18)
//		System.out.println("You can Vote");
//		
//		System.out.println("You can'n Vote");
		
		
//		System.out.println("------if else------");
//		int age=1;
//		if(age>=18)
//		System.out.println("You can Vote");
//		else
//		System.out.println("You can't Vote");
		
//		System.out.println("------if else if------");
//		
//		

//		System.out.println("Enter marks");
//		int marks=sc.nextInt();
//		
//		if(marks>=60 && marks<=100)
//			System.out.println("First Division");
//		else if(marks>=45 && marks<60)
//			System.out.println("Second Division");
//		else if(marks>=33 && marks<45)
//			System.out.println("Third Division");
//		else if(marks<33 && marks>=0)
//			System.out.println("Fail");
//		else
//			System.out.println("please enter no between 1 to 100");
		
//		System.out.println("------nested else------");
//		System.out.println("Enter Age");
//		int age=sc.nextInt();
//		System.out.println("Enter Weight");
//		int weight=sc.nextInt();
//		System.out.println("Enter Blood");
//		int blood=sc.nextInt();
//		
//		if(age>=18)
//		{
//			if(weight>45)
//			{
//				
//					if(blood>9)
//					{
//					System.out.println("You can donate the blood");
//					}
//					else
//					{
//					System.out.println("No blood found ,Eat beat root Twice a day");
//					}
//			}
//			else
//			{
//			System.out.println("UW,Drink banana shake twice a day");
//			}
//		}
//		else
//		{
//			System.out.println("UA,Pahle bade ho jao beta");
//		}
		
		System.out.println("Enter any number between 1 to 4");
		int n=sc.nextInt();	
		
		switch(n)
		{
		case 1:
			{
				System.out.println("You entered 1");
				break;	
			}
			
		
		case 2:
			{
				System.out.println("You entered 2");
			}
			break;
		
		case 3:
			{
				System.out.println("You entered 3");
			}
			break;
		
		case 4:
			{
				System.out.println("You entered 4");
				break;
			}
		default:
		{
			System.out.println("Andha hai kya upar dekh kr input dal");
		}
		
		
		}
		
		
		
	}
}