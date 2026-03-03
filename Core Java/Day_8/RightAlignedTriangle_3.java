    // WAJP to print Right Aligned Triangle Pattern
    // * * * * *
    //   * * * *
    //     * * *
    //       * *
    //         *
    package Day_8;

    public class RightAlignedTriangle_3 {
        public static void main(String[] args) {
            int rows = 5;

            for (int i = rows; i >= 1; i--) {
                for (int k = 1; k < rows - i + 1; k++) {
                    System.out.print("  ");
                }

                for (int j = 1; j <= i; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
    }
