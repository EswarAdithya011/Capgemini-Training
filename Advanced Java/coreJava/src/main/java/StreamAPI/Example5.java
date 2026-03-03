//Write a Java program that:
//
//1. Takes n strings as input
//
//2. Stores them in a List<String>
//
//3. Uses Stream API to:
//
//4. Find the first string that starts with letter 'S' or 's'
//
//5. Prints that string

package StreamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Example5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		List<String> stringList = new ArrayList<String>();
		
		for (int i = 0; i < n; i++) {
			stringList.add(sc.next());
		}
		
		String name = stringList.stream()
								.filter(o -> o.toLowerCase().startsWith("s"))
								.findFirst()
								.orElse("Not Found");
		
		System.out.print(name);
	}

}
