package Day_7;

public class arrays {
    public static void main(String[] args) {
        int[] arr = new int[5];
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        System.out.println("Elements of the array:");
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);

        System.out.println("Length of the array: " + arr.length);

        System.out.println("Iterating through the array using a for loop:");
        
        int []ar = {5, 15, 25, 35, 45};
        for (int i = 0; i < ar.length; i++) {
            System.out.println(ar[i]);
        }
    }
}
