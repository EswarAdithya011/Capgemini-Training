package Day6;
import java.util.Arrays;
import java.util.Scanner;
public class Arrayss {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr = new int[5];
		arr[0] = 10;
		arr[1] = 30;
		arr[3] = 40;
		arr[4] = 50;

		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
		
		System.out.println("---------------------");
		int[] ar = { 100, 2, 30, 10, 5 };
		Arrays.sort(ar);
		for (int i = 0; i < ar.length; i++)
			System.out.println(ar[i]);
		System.out.println("---------------------");
		int[] ar1 = new int[5];
		System.out.println("Enter Array Element");
		for (int i = 0; i < ar.length; i++)
			ar1[i]=sc.nextInt();
		
		System.out.println("Entered Array is");
		for (int i = 0; i < ar.length; i++)
			System.out.println(ar1[i]);

	}
}