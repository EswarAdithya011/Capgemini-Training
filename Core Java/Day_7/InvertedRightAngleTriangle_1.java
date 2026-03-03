// Write a Java program to print the following rectangle pattern:
// * * * * *
// * * * *
// * * *
// * *
// *

package Day_7;

public class InvertedRightAngleTriangle_1 {
    public static void main(String[] args) {
        int rows = 5;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows - i + 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}