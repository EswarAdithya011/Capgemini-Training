public class Typecasting {
	public static void main(String[] args) {
		System.out.println("------------Widening----------");
		
		byte b = 100;
		int  i = b;
		System.out.println(b);
		System.out.println(i);
		
		long l = 2000;
		float f = l;
		System.out.println(l);
		System.out.println(f);
		
		System.out.println("------------Narrowing----------");
		
		int ni = 20;
		byte nb = (byte) ni;
		System.out.println(ni);
		System.out.println(nb);
		
		short ns = (short) ni;
		System.out.println(ns);
		
	}
}