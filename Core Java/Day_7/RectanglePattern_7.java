// Write a Java program to print the following rectangle pattern:
// A B C D E
// F G H I J
// K L M N O
// P Q R S T
// U V W X Y
package Day_7;

public class RectanglePattern_7 {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 5;
        char ch = 'A';
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                System.out.print(ch + " ");
                ch++;
            }
            System.out.println();
        }
    }
}
