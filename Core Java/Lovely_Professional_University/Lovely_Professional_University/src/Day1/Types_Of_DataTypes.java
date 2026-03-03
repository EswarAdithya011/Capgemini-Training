package Day1;

public class Types_Of_DataTypes {

	public static void main(String ...args) {

		        int num = 10;
		        double price = 12.34;
		        char letter = 'A';
		        boolean flag = true;
		        float fnum = 5.5f;
		        long bigNum = 123456789L;
		        short smallNum = 32000;
		        byte b = 100;

		        // Using wrapper classes and getClass()
		        System.out.println(((Object) num).getClass().getSimpleName());
		        System.out.println(((Object) price).getClass().getSimpleName());
		        System.out.println(((Object) letter).getClass().getSimpleName());
		        System.out.println(((Object) flag).getClass().getSimpleName());
		        System.out.println(((Object) fnum).getClass().getSimpleName());
		        System.out.println(((Object) bigNum).getClass().getSimpleName());
		        System.out.println(((Object) smallNum).getClass().getSimpleName());
		        System.out.println(((Object) b).getClass().getSimpleName());
	

	}
}