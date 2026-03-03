// Write a program to check whether two arrays are identical or not. Take input for both arrays from the user.

package Day_7;

import java.util.*;

public class checking_2_arrays_are_identical_or_not {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of array 1: ");
		int size1 = sc.nextInt();
		int[] arr1 = new int[size1];

		System.out.print("Enter the Elements for array 1: ");
		for (int i = 0; i < size1; i++) {
			arr1[i] = sc.nextInt();
		}

		System.out.print("Enter the size of array 2: ");
		int size2 = sc.nextInt();
		int[] arr2 = new int[size2];

		System.out.print("Enter the Elements for array 2: ");
		for (int i = 0; i < size2; i++) {
			arr2[i] = sc.nextInt();
		}

		boolean isIdentical = true;

		if (size1 != size2)
			isIdentical = false;
		else {
			for (int i = 0; i < size2; i++) {
				if (arr1[i] != arr2[i]) {
					isIdentical = false;
					break;
				}
			}

			if (isIdentical == true)
				System.out.print("Both arrays are Identical");
			else
				System.out.print("Both arrays are not Identical");

			sc.close();
		}
	}
}
