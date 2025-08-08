package basicSortingAlgorithm;
import java.util.*;

public class selectionsort {  // Renamed class to follow Java naming conventions
    public static void selectionSort(int arr[]) {  // Renamed method to avoid conflict
        for (int i = 0; i < arr.length - 1; i++) {  // Fixed loop condition
            int minpos = i;
            for (int j = i + 1; j < arr.length; j++) {  // Fixed loop condition
                if (arr[minpos] > arr[j]) {
                    minpos = j;
                }
            }
            // Swap
            int temp = arr[minpos];
            arr[minpos] = arr[i];
            arr[i] = temp;
        }
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};
        selectionSort(arr);  // Updated method name
        printArr(arr);
    }
}
