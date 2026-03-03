package StreamApi.Map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class O3_Perform_Operation_In_Every_Data {

	public static void main(String[] args) {
		List<Integer> numbersList = Arrays.asList(2, 3, 4, 5);
		List<Integer> res = new ArrayList();

		System.out.println("------Before java 8/Without using Stream------");
		for (int num : numbersList) {
			System.out.println(num * 3);
		}
		System.out.println("------Before java 8/Without using Stream Add to Another Collection------");
		for (int num : numbersList) {
			res.add(num * 3);
		}
		System.out.println(res);

		System.out.println("------After java 8/using Stream Add to Another Collection------");
		res = numbersList.stream().map(r -> r * 3).collect(Collectors.toList());
		System.out.println(res);
	
		System.out.println("------After java 8/using Stream Directly Print------");
		numbersList.stream().map(r -> r * 3).forEach(re -> System.out.println(re));

		System.out.println("------After java 8/using Stream Directly Print 2ndWay------");
		numbersList.stream().map(r -> r * 3).forEach(System.out::println);

	}
}