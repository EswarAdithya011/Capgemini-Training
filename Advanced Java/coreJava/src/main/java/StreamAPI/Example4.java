//Write a Java program that:
//
//1. Takes n strings as input
//
//2. Stores them in a List<String>
//
//3. Uses Stream API to concatenate all strings into a single string separated by spaces
//
//4. Prints the final combined string

package StreamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Example4 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		List<String> list = new ArrayList<>();
		
		for (int i = 0; i < n; i++) {
			list.add(sc.nextLine());
		}
		
		String resultString = list.stream()
								  .reduce("", (a, b) -> a + " " + b);
		
		System.out.println(resultString.trim());
		
		
	}

}
