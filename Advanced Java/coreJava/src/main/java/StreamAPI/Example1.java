// Given a list of names - print only those that start with 'R', convert them to uppercase, sort them alphabetically, and display the result
package StreamAPI;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import Lists.Student3;

public class Example1 {
	public static void main(String[] args) {
		Student3 s1 = new Student3(12311, "REswar", 21);
		Student3 s2 = new Student3(12312, "Adithya", 21);
		
		Student3 s3 = new Student3(12313, "RKorrapolu", 21);
		
		Set<Student3> students = new HashSet<Student3>();
		
		students.addAll(Arrays.asList(s1, s2, s3));
		
		students.stream()
											   .filter(n -> n.getName().startsWith("R"))
											   .map(n -> n.getName().toUpperCase())
											   .sorted()
											   .forEach(System.out::println);							
	}
}
