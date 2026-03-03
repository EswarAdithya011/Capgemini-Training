package StreamApi.Filter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Filter1 {

	public static void main(String[] args) {
		List<String> names=Arrays.asList("Keshav","Anjan","Ishwar","Naman","Lucky");
	List<String>namen=new ArrayList();
	
	//By Stream API
//	namen=names.stream().filter(str->str.length()>5 && str.length()<8).collect(Collectors.toList());
//	System.out.println(namen);
	
	//2nd Way
//names.stream().filter(str->str.length()>5 && str.length()<8).forEach(str->System.out.println(str));
	
	//3rd Way
	names.stream().filter(str->str.length()>5 && str.length()<8).forEach(System.out::println);

	
	}
}