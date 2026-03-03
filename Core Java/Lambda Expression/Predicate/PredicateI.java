package FunctionalInterface.Predicate;

import java.util.function.*;

//interface Predicate<T>
//{
//public abstract boolean test(T t);
//}

public class PredicateI {

	public static void main(String[] args) {
		// Ex - 1
		// Predicate<Integer >pr=i->(i>=10);

		Predicate<Integer> p = i -> (i > 10);
		System.out.println(p.test(10));

		// Ex - 2
		Predicate<String> pr = s -> (s.length() > 4);
		System.out.println(pr.test("welcome"));
		System.out.println(pr.test(" "));

		// Ex - 3
		String[] names = { "Ravi", "Raja", "Rajan", "Deepak" };
		for (String name : names) {
			if (pr.test(name)) {
				System.out.println(name);
			}
//			if(name.length()>4)// 10 cond
//			{
//				System.out.println(name);
//			}

			// Ex - 4

		}
	}
}