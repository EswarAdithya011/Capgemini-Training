// Write a Java program to print the following rectangle pattern:
// 1
// 1 0
// 1 0 1
// 1 0 1 0
// 1 0 1 0 1

package Day_7;

public class RightAngleTrainglePattern_8 {
    public static void main(String[] args) {
        int rows = 5;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j % 2 == 1 ? "1 " : "0 ");
            }
            System.out.println();
        }
    }
}