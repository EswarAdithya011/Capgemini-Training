// Program to check if two strings are anagram. (Mother-in-law, Hitler women). No need to use scanner.
package Day_11;

import java.util.Arrays;

public class StringCompare {
    public static void main(String[] args) {
        String str1 = "Mother-in-law";
        String str2 = "Hitler women";
        str1 = str1.replaceAll("[\\s-]", "").toLowerCase();
        str2 = str2.replaceAll("[\\s-]", "").toLowerCase();
        char[] charArray1 = str1.toCharArray();
        char[] charArray2 = str2.toCharArray();
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);
        if (Arrays.equals(charArray1, charArray2)) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        }
    }
}
