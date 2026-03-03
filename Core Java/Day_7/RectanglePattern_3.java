// Write a Java program to print the following rectangle pattern:
// 1 2 3 4 5
// 6 7 8 9 1
// 2 3 4 5 6
// 7 8 9 1 2
// 3 4 5 6 7
package Day_7;

public class RectanglePattern_3 {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 5;
        int count = 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                System.out.print(count + " ");
                if (count == 9)
                    count = 1;
                else
                    count++;
            }
            System.out.println();
        }
    }
}
