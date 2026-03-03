package Day_7;

public class sorting_of_an_array {

    public static void main(String[] args) {

        int[] arr = { 10, 5, 4, 9, 2, 1, 6, 3, 8, 7, 10 };

        System.out.println("Array Before Sorting:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("arr[" + i + "] = " + arr[i]);
        }

        // Sorting the array in ascending order using Bubble Sort
        bubbleSort(arr);

        System.out.println("Array After Sorting:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("arr[" + i + "] = " + arr[i]);
        }
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
