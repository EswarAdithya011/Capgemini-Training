// Write a program to find palindrome numbers in an array.
package Day_7;

public class finding_palindrome_no_in_an_array {
    public static void main(String[] args) {
        int[] arr = { 121, 123, 454, 789, 676, 890, 111 };
        System.out.println("Palindrome numbers in the array:");
        for (int num : arr) {
            if (isPalindrome(num)) {
                System.out.println(num);
            }
        }
    }

    public static boolean isPalindrome(int num) {
        int originalNum = num;
        int reversedNum = 0;

        while (num != 0) {
            int digit = num % 10;
            reversedNum = reversedNum * 10 + digit;
            num /= 10;
        }

        return originalNum == reversedNum;
    }
}
