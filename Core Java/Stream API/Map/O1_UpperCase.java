package StreamApi.Map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class O1_UpperCase {

	public static void main(String[] args) {
		List<String> vehicles = Arrays.asList("bus", "car", "bicycle", "flight");
		List<String> vehiclesListinUpperCase = new ArrayList<String>();

		System.out.println("------Without using stream------");
		for (String name : vehicles) {
			vehiclesListinUpperCase.add(name.toUpperCase());
		}
		System.out.println(vehiclesListinUpperCase);

		
		System.out.println("------With stream------");
		vehiclesListinUpperCase = vehicles.stream().map(name -> name.toUpperCase()).collect(Collectors.toList());
		System.out.println(vehiclesListinUpperCase);
	}
}