// Write a Java program that:

//1. Takes n integers as input from the user.
//
//2. Stores them in a List.
//
//3. Filters only the even numbers.
//
//4. Multiplies each even number by 10.
//
//5. Displays the resulting list.

package StreamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Example2 {
	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			int n = sc.nextInt();
			
			
			List<Integer> integers = new ArrayList<>();
			for (int i = 0; i < n; i++) {
				integers.add(sc.nextInt());
			}
			
			List<Integer> result = integers.stream()
					.filter(no -> no % 2 == 0)
					.map(no -> no * 10)
					.collect(Collectors.toList());
			
			System.out.println(result);	
			
			sc.close();
	}
}	
