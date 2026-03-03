package StreamApi.FlatMap_Method;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class O1_Flatmap_Operation_On_Integer {

	public static void main(String[] args) {
		
		System.out.println("-----Map-----");
		List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5, 6);
		List<Integer> list2 = list1.stream().map(n -> n + 10).collect(Collectors.toList());
		System.out.println(list2);

		System.out.println("-----Flatmap------");
		List<Integer> lst1=Arrays.asList(1,2);
		List<Integer> lst2=Arrays.asList(3,4);
		List<Integer> lst3=Arrays.asList(5,6);

		List<List<Integer>>finalList=Arrays.asList(lst1,lst2,lst3);
		
		System.out.println("-----Flatmap------");
		List<Integer>finalresult=finalList.stream().flatMap(x->x.stream()).collect(Collectors.toList());
		System.out.println(finalresult);
	
		System.out.println("-----Flatmap and Map------");
		List<Integer>finalresult1=finalList.stream().flatMap(x->x.stream().map(n->n+10)).collect(Collectors.toList());
		System.out.println(finalresult1);
	
	}
}