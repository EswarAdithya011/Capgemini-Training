//Write a Java program that:
//
//1. Takes n integers as input
//
//2. Stores them in a List<Integer>
//
//3. Filters numbers greater than 7 using Stream API
//
//4. Displays the resulting list

package StreamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Example3 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n  = sc.nextInt();
		List<Integer> list = new ArrayList<>();
		
		for(int i = 0; i < n; i++) {
			list.add(sc.nextInt());
		}
		
		list.stream()
			.filter(no -> no > 7)
			.forEach(System.out::println);
		
		sc.close();
	}
}
