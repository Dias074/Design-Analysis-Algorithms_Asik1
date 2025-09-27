
    import java.util.Arrays;
import java.util.Random;

    public class QuickSort {
        public static void main(String[] args) {
            int[] arr = {10, 7, 8, 9, 1, 5};
            System.out.println("Unsorted array: " + Arrays.toString(arr));
            quickSort(arr, 0, arr.length - 1);
            System.out.println("Sorted array: " + Arrays.toString(arr));
        }

        public static void quickSort(int[] arr, int low, int high) {
            if (low < high) {
                int pi = partition(arr, low, high);
                quickSort(arr, low, pi - 1);
                quickSort(arr, pi + 1, high);
            }
        }

        public static int partition(int[] arr, int low, int high) {
            Random rand = new Random();
            int pivotIndex = low + rand.nextInt(high - low);
            int pivot = arr[pivotIndex];
            swap(arr, pivotIndex, high);

            int i = low - 1;
            for (int j = low; j < high; j++) {
                if (arr[j] <= pivot) {
                    i++;
                    swap(arr, i, j);
                }
            }
            swap(arr, i + 1, high);
            return i + 1;
        }

        private static void swap(int[] arr, int i, int j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }


