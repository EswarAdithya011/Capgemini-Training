package StreamApi.FlatMap_Method;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class O2_Flatmap_On_Names {

	public static void main(String[] args) {
List<String> sectionA =Arrays.asList("Mohit","Naman","Nityam");
List<String> sectionB =Arrays.asList("Prachi","Khushi","Zomaina");
List<String> sectionC =Arrays.asList("Sohel","Anjan","Keshav");
	
	List<List<String>>students=new ArrayList<List<String>>();
	students.add(sectionA);
	students.add(sectionB);
	students.add(sectionB);

	
System.out.println("-----Before java 8-----");
	for(List<String>std:students)
	{
		for(String name:std)
		{
			System.out.println(name);
		}
	}
	
	System.out.println("-----Using Steam API-----");
	List<String>stdata=students.stream().flatMap(list->list.stream()).collect(Collectors.toList());
	System.out.println(stdata);
	}
}