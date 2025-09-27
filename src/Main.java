//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;
import java.awt.Point;

public class Main {
    public static void main(String[] args) {
        // Тестирование MergeSort
        System.out.println("MergeSort Test:");
        int[] arr1 = {12, 11, 13, 5, 6, 7};
        System.out.println("Unsorted array: " + Arrays.toString(arr1));
        MergeSort.mergeSort(arr1);
        System.out.println("Sorted array: " + Arrays.toString(arr1));
        System.out.println();

        // Тестирование QuickSort
        System.out.println("QuickSort Test:");
        int[] arr2 = {10, 7, 8, 9, 1, 5};
        System.out.println("Unsorted array: " + Arrays.toString(arr2));
        QuickSort.quickSort(arr2, 0, arr2.length - 1);
        System.out.println("Sorted array: " + Arrays.toString(arr2));
        System.out.println();

        // Тестирование Deterministic Select (Median of Medians)
        System.out.println("Deterministic Select Test:");
        int[] arr3 = {12, 3, 5, 7, 19};
        int k = 2;
        System.out.println("The " + k + "th smallest element is " + DeterministicSelect.select(arr3, k));
        System.out.println();

        // Тестирование Closest Pair of Points
        System.out.println("Closest Pair of Points Test:");
        Point[] points = {new Point(0, 0), new Point(1, 1), new Point(4, 4), new Point(6, 6)};
        System.out.println("Closest Pair Distance: " + ClosestPair.closestPair(points));
    }
}
