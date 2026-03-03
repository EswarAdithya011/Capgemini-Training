// Write a Java program to print the following rectangle pattern:
// Z Z Z Z Z
// Y Y Y Y Y
// X X X X X
// W W W W W
// V V V V V
package Day_7;

public class RectanglePattern_5 {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 5;
        
        for (int i = 1; i <= rows; i++) {
            char ch = 'Z';
            for (int j = 1; j <= cols; j++) {
                System.out.print(ch + " ");
                ch--;
            }
            System.out.println();
        }
    }
}
