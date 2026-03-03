// WAJP to print Right Aligned Triangle Pattern
//         5
//       5 4
//     5 4 3
//   5 4 3 2
// 5 4 3 2 1
package Day_8;

public class RightAlignedTriangle_2 {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            for (int k = 1; k < rows - i + 1; k++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(rows + 1 - j + " ");
            }
            System.out.println();
        }
    }
}
