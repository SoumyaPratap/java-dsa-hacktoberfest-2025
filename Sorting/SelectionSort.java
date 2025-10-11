package Sorting;

public class SelectionSort {

    /*
    time complaxity -O(n²)
    space complaxity-O(1)
     */
    public static void selectionSort1(int arr[]) {


        for (int i = 0; i < arr.length - 1; i++) {
            int smallest = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[smallest] > arr[j]) {

                    smallest = j;
                }


            }
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;


        }


    }


    public static void main(String[] args) {

        int arr[] = {3, 5, 2, 9, 6, 7, 4, 5, 8};

        selectionSort1(arr);


        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

}