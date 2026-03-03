package FunctionalInterface.Function;

import java.util.function.Function;

public class Demo {
	public static void main(String[] args) {
	//Ex-1
		Function<Integer,Integer>f=n->n*n;

System.out.println(f.apply(5));
System.out.println(f.apply(25));
System.out.println(f.apply(15));

	//Ex-2
//String--->Length---->Integer
Function <String,Integer> fn=s->s.length();
	
System.out.println(fn.apply("Java Program"));
	}
}