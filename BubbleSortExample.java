// Problem: b. Write a Java program to sort an array of given integers using the Bubble n
// and Descending) Algorithm, Input need to take from keyboard

// Original Array:[7, -5, 3,2, 1, 0, 45) i
// Sorted Array : [-5,0, 1,2,3,7,45 :]

// Solution: ------->


import java.util.Scanner;

public class BubbleSortExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Input array size
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Step 2: Input array elements
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 3: Display original array
        System.out.print("Original Array: ");
        printArray(arr);

        // Step 4: Sort ascending
        bubbleSortAscending(arr.clone());

        // Step 5: Sort descending
        bubbleSortDescending(arr.clone());

        sc.close();
    }

    // Bubble Sort in Ascending Order
    public static void bubbleSortAscending(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.print("Sorted Array (Ascending): ");
        printArray(arr);
    }

    // Bubble Sort in Descending Order
    public static void bubbleSortDescending(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.print("Sorted Array (Descending): ");
        printArray(arr);
    }

    // Utility function to print arrays
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
