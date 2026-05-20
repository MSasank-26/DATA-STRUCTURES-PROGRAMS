/*
Question:
WAP to implement linear search and binary search.
*/

import java.util.Scanner;

public class LinearAndBinarySearch {

    // Linear Search
    static int linearSearch(int arr[], int key) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key)
                return i;
        }

        return -1;
    }

    // Binary Search
    static int binarySearch(int arr[], int key) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid] == key)
                return mid;

            else if (arr[mid] < key)
                low = mid + 1;

            else
                high = mid - 1;
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = {10, 20, 30, 40, 50, 60};

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        int linearResult = linearSearch(arr, key);

        if (linearResult != -1)
            System.out.println("Linear Search: Element found at index " + linearResult);

        else
            System.out.println("Linear Search: Element not found");

        int binaryResult = binarySearch(arr, key);

        if (binaryResult != -1)
            System.out.println("Binary Search: Element found at index " + binaryResult);

        else
            System.out.println("Binary Search: Element not found");

        sc.close();
    }
}
