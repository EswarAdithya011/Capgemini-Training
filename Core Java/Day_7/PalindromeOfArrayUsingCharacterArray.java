package Day_7;

public class PalindromeOfArrayUsingCharacterArray {
    public static void main(String[] args) {
        char[] arr = { 'r', 'a', 'c', 'e', 'c', 'a', 'r' };
        boolean isPalindrome = true;

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            if (arr[left] != arr[right]) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println("The character array forms a palindrome.");
        } else {
            System.out.println("The character array does not form a palindrome.");
        }
    }
}
