package StreamApi.Sorted;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class O1_Sorted_data {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(2, 9, 5, 1, 4, 6, 7, 3, 5, 2, 4, 10, 2);
		List<Integer> newlist = list.stream().sorted().collect(Collectors.toList());
		System.out.println(newlist);
	
		System.out.println("-----Using forEach-----");
		list.stream().sorted().forEach(lst->System.out.println(lst));

		System.out.println("-----Using Method References :-----");
		list.stream().sorted().forEach(System.out::println);

		System.out.println("----SortData in decending Order-----");
		list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

	}
}