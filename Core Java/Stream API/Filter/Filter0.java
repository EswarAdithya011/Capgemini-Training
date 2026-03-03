package StreamApi.Filter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Filter0 {

	public static void main(String[] args) {
//ArrayList <Integer>numberList = new ArrayList<Integer>();
//	numberList.add(10);
//	numberList.add(15);
//	numberList.add(20);
//	numberList.add(25);
//	numberList.add(30);

		List<Integer> numberList = Arrays.asList(10, 15, 20, 25, 30);
		List<Integer> evennumberList = new ArrayList();

		System.out.println("-----Before Java 8 / Without using streams-----");
		for (int n : numberList) {
			if (n % 2 == 0)
				evennumberList.add(n);
		}
		System.out.println(evennumberList);

		System.out.println("------ with streams------");
		evennumberList = numberList.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
		System.out.println(evennumberList);

		System.out.println("-----Second Way----");
//List l=	numberList	.stream()
//					.filter(num->num%2==1).collect(Collectors.toList());
//System.out.println("List- " +l);

		// Print value after Filter Don't save in Collection

		// Using Consumer of Lambda Expression
		numberList.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.println(n));

		System.out.println("------Another way-------"); 
		numberList.stream().filter(n -> n % 2 == 0).forEach(System.out::println);

	}
}
