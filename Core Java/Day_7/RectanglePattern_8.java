// Write a Java program to print the following rectangle pattern:
// 1 0 1 0 1
// 0 1 0 1 0
// 1 0 1 0 1
// 0 1 0 1 0
// 1 0 1 0 1
package Day_7;

public class RectanglePattern_8 {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 5;
        byte isOne = 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print((int) isOne + " "); // ("1");
                } else {
                    System.out.print((int) (1 - isOne) + " "); // ("0");
                }
            }
            System.out.println();
        }
    }
}