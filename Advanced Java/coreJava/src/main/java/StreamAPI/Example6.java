//Write a Java program that:
//
//1. Takes n sentences as input from the user
//
//2. Stores them in a List<String>
//
//3. Uses Stream API to find the maximum length of the sentences
package StreamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Example6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			
		int n = sc.nextInt();
		List<String> list = new ArrayList<>();
		
		for (int i = 0; i < n; i++) {
			list.add(sc.next());
		}
		
		int length = list.stream()
						 .mapToInt(String::length)
					     .max()
					     .orElse(0);
		
		System.out.println(length);
	}
}
