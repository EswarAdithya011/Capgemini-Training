package StreamApi.Filter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Filter2 {

	public static void main(String[] args) {
List<String> words=Arrays.asList("Apple",null,"Mango","Fruit","Book",null,"Car");
List<String> res=new ArrayList<String>();
	

res=words.stream().filter(w->w!=null).collect(Collectors.toList());
System.out.println(res);
	
	}
}