
    import java.util.Arrays;

    public class DeterministicSelect {
        public static void main(String[] args) {
            int[] arr = {12, 3, 5, 7, 19};
            int k = 2;
            System.out.println("The " + k + "th smallest element is " + select(arr, k));
        }

        public static int select(int[] arr, int k) {
            return medianOfMedians(arr, 0, arr.length - 1, k - 1);
        }

        private static int medianOfMedians(int[] arr, int left, int right, int k) {
            if (left == right) return arr[left];

            int pivotIndex = partition(arr, left, right);
            if (k == pivotIndex) return arr[k];
            else if (k < pivotIndex) return medianOfMedians(arr, left, pivotIndex - 1, k);
            else return medianOfMedians(arr, pivotIndex + 1, right, k);
        }

        private static int partition(int[] arr, int left, int right) {
            int pivot = arr[right];
            int i = left;
            for (int j = left; j < right; j++) {
                if (arr[j] < pivot) {
                    swap(arr, i, j);
                    i++;
                }
            }
            swap(arr, i, right);
            return i;
        }

        private static void swap(int[] arr, int i, int j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }


