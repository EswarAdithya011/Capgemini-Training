// WAJP to print Right Aligned Triangle Pattern
//        1
//      1 2 1
//    1 2 3 2 1
//  1 2 3 4 3 2 1
//1 2 3 4 5 4 3 2 1

package Day_8;

public class PyramidPattern_2 {

    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            for (int k = 1; k < rows - i + 1; k++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= (2 * i - 1); j++) {
                int num = j <= i ? j : 2 * i - j;
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
