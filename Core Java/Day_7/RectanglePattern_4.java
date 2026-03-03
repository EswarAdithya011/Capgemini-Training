// Write a Java program to print the following rectangle pattern:
// A B C D E
// A B C D E
// A B C D E
// A B C D E
// A B C D E
package Day_7;

public class RectanglePattern_4 {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 5;

        for (int i = 1; i <= rows; i++) {
            int count = 1;
            for (int j = 1; j <= cols; j++) {
                System.out.print((char) (count + 64) + " ");
                count++;
            }
            System.out.println();
        }
    }
}
