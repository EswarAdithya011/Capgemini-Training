package StreamApi.Map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
	int empid;
	String empname;
	int salary;

	Employee(int empid, String empname, int salary) {
		this.empid = empid;
		this.empname = empname;
		this.salary = salary;
	}
}
public class O4_Filter_Map_Combination {
//	Collection-->stream-->Filter-->map-->collect
	public static void main(String[] args) {
List<Employee> emp=new ArrayList<Employee>();
	
emp.add(new Employee(1, "Prachi", 50000));
emp.add(new Employee(2, "Iram", 45000));
emp.add(new Employee(3, "Khushi", 32000));
emp.add(new Employee(4, "Bhargavi", 32000));
emp.add(new Employee(5, "Mandira", 15000));

System.out.println("----Add Data to List in new Ways----");
List<Employee> emp1=Arrays.asList(
		new Employee(1, "Prachi", 50000),
		new Employee(2, "Iram", 45000),
		new Employee(3, "Khushi", 32000),
		new Employee(4, "Bhargavi", 30000),
		new Employee(5, "Mandira", 15000)
		);

System.out.println("-----without Stream print salary more then 30k----");
for(Employee data:emp)
{
	if(data.salary>30000) {
	System.out.println(data.salary);}
}

System.out.println("----Using Stream-Combination of filter and stream----");
List empsal=emp.stream()
				.filter(e->e.salary>30000)
				.map(e->e.salary)
				.collect(Collectors.toList());
	
	System.out.println(empsal);
	}
}
