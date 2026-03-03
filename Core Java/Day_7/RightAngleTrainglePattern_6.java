// Write a Java program to print the following rectangle pattern:

// Z
// Z Y
// Z Y X
// Z Y X W
// Z Y X W V

package Day_7;

public class RightAngleTrainglePattern_6 {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            char ch = 'Z';
            for (int j = 1; j <= i; j++) {
                System.out.print(ch + " ");
                ch--;
            }
            System.out.println();
        }
    }
}