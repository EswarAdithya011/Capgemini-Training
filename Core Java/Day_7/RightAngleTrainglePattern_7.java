// Write a Java program to print the following rectangle pattern:
// l
// m n 
// o p q
// r s t u
// v w x y z

package Day_7;

public class RightAngleTrainglePattern_7 {
    public static void main(String[] args) {
        int rows = 5;
        char ch = 'l';
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(ch + " ");
                ch++;
            }
            System.out.println();
        }
    }
}