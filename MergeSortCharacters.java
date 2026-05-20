/*
Question:
Write a Program to read N individual characters
and display them in alphabetical order using merge sort.
*/

import java.util.Scanner;

public class MergeSortCharacters {

    // Merge method
    void merge(char arr[], int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        char L[] = new char[n1];
        char R[] = new char[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];

        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0;

        int k = left;

        while (i < n1 && j < n2) {

            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }

            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // MergeSort method
    void mergeSort(char arr[], int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of characters: ");
        int n = sc.nextInt();

        char arr[] = new char[n];

        System.out.println("Enter characters:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.next().charAt(0);
        }

        MergeSortCharacters ms = new MergeSortCharacters();

        ms.mergeSort(arr, 0, n - 1);

        System.out.println("Characters in Alphabetical Order:");

        for (char ch : arr) {
            System.out.print(ch + " ");
        }

        sc.close();
    }
}
