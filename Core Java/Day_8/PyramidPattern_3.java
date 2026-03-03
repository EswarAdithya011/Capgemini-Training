// WAJP to print Right Aligned Triangle Pattern
//        1
//      1 0 1
//    1 0 1 0 1
//  1 0 1 0 1 0 1
//1 0 1 0 1 0 1 0 1

package Day_8;

public class PyramidPattern_3 {

    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            for (int k = 1; k < rows - i + 1; k++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= (2 * i - 1); j++) {
                int num = j % 2;
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
