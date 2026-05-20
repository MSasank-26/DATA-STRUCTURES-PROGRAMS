/*
Question:
Write a Program to implement Binary search on the given sequence:
12,33,42,51,66,73,87,99,101
*/

import java.util.Scanner;

public class BinarySearchSequence {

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

        int arr[] = {12,33,42,51,66,73,87,99,101};

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        int result = binarySearch(arr, key);

        if (result != -1)
            System.out.println("Element found at index " + result);

        else
            System.out.println("Element not found");

        sc.close();
    }
}
