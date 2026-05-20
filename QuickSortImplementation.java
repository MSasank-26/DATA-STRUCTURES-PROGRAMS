/*
Question:
Write a program to implement the quicksort.
*/

public class QuickSortImplementation {

    // Partition method
    int partition(int arr[], int low, int high) {

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] < pivot) {

                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // QuickSort method
    void quickSort(int arr[], int low, int high) {

        if (low < high) {

            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Display array
    void display(int arr[]) {

        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int arr[] = {50, 20, 40, 10, 80, 30};

        QuickSortImplementation qs = new QuickSortImplementation();

        System.out.println("Before Sorting:");
        qs.display(arr);

        qs.quickSort(arr, 0, arr.length - 1);

        System.out.println("After Sorting:");
        qs.display(arr);
    }
}
