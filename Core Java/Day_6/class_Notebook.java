// 3. Create a class Notebook, create two static variables no of pages and price.
// Use a method to accept these two data and initialize the variables, and create a display method. 
// Create two objects in main method and call the methods using these objects.
package Day_6;

import java.util.Scanner;

public class class_Notebook {
    public static int noOfPages;
    public static float price;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        class_Notebook notebook1 = new class_Notebook();
        System.out.println("Enter details for Notebook 1:");
        notebook1.acceptDetails(sc);
        notebook1.displayDetails();

        class_Notebook notebook2 = new class_Notebook();
        System.out.println("Enter details for Notebook 2:");
        notebook2.acceptDetails(sc);
        notebook2.displayDetails();

        sc.close();
    }

    public void acceptDetails(Scanner sc) {
        System.out.print("Enter number of pages: ");
        noOfPages = sc.nextInt();
        System.out.print("Enter price: ");
        price = sc.nextFloat();
    }

    public void displayDetails() {
        System.out.println("Number of Pages: " + noOfPages);
        System.out.println("Price: " + price);
    }
}
