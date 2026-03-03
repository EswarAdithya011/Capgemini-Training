package FunctionalInterface.Predicate;

import java.util.function.Predicate;

//Joining Predicates - and ,or , negate
//p1 -- check number is even
//p2 -- checks greater then 50
public class EvenOdd {
	public static void main(String[] args) {
		int[] a = { 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55, 60, 65 };
		Predicate<Integer> p1 = i -> (i % 2 == 0);
		Predicate<Integer> p2 = i -> (i > 40);
		System.out.println("Number are greater than 50 and even");
		for (Integer n : a)
			if (p1.and(p2).test(n))//(p1.test(n) && p2.test(n))
			// if(p1.test(n))
			// if (p2.test(n))
				System.out.println(n);

	}

}
