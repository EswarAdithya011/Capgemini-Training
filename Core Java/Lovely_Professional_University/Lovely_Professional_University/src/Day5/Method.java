package Day5;

public class Method {

	public static void main(String[] args) {

		System.out.println("Program Starts");
		sum();
		System.out.println(add(50,55));
		System.out.println("Program Closed");
		
		
		
		if(add(55,45)>100)
		{
			System.out.println("Pass");
		}
			else 
			{
			System.out.println("Fail");
			}
		}

	public static void sum() {
		int a = 50;
		int b = 45;
		int sum = a + b;
		System.out.println(sum);
	}
	public static int add(int a, int b) {
		return a+b;
	}}