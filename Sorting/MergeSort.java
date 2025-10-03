/**
 * Merge Sort Algorithm
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

public class MergeSort {

    public void sort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        mergeSort(array);
    }

    private void mergeSort(int[] array) {
        int length = array.length;
        if (length < 2) {
            return;
        }

        int mid = length / 2;
        int[] leftHalf = new int[mid];
        int[] rightHalf = new int[length - mid];

        for (int i = 0; i < mid; i++) {
            leftHalf[i] = array[i];
        }
        
        for (int i = mid; i < length; i++) {
            rightHalf[i - mid] = array[i];
        }

        mergeSort(leftHalf);
        mergeSort(rightHalf);

        merge(array, leftHalf, rightHalf);
    }

    private void merge(int[] originalArray, int[] leftHalf, int[] rightHalf) {
        int leftSize = leftHalf.length;
        int rightSize = rightHalf.length;

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < leftSize && j < rightSize) {
            if (leftHalf[i] <= rightHalf[j]) {
                originalArray[k] = leftHalf[i];
                i++;
            } else {
                originalArray[k] = rightHalf[j];
                j++;
            }
            k++;
        }

        while (i < leftSize) {
            originalArray[k] = leftHalf[i];
            i++;
            k++;
        }

        while (j < rightSize) {
            originalArray[k] = rightHalf[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {
        MergeSort sorter = new MergeSort();
        int[] numbers = {38, 27, 43, 3, 9, 82, 10};
        
        System.out.println("Original array: " + Arrays.toString(numbers));
        
        sorter.sort(numbers);
        
        System.out.println("Sorted array:   " + Arrays.toString(numbers));
    }
}
