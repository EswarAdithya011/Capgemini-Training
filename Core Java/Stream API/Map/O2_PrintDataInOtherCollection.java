package StreamApi.Map;

import java.util.Arrays;
import java.util.List;

public class O2_PrintDataInOtherCollection {

	public static void main(String[] args) {
		List<String> vehicles = Arrays.asList("bus", "car", "bicycle", "flight");

		System.out.println("------- Before java 8 / without using stream-------");
		for (String name : vehicles) {
			System.out.println(name.length());
		}

		System.out.println("------- After java 8 / using stream-------");
		vehicles.stream().map(vname -> vname.length()).forEach(len -> System.out.println(len));

		System.out.println("------- After java 8 / using stream Second Way-------");
		vehicles.stream().map(vname -> vname.length()).forEach(System.out::println);

	}
}