package Sorting;

public class InsertionSort {

    /*

   time complaxity- O(n²)
   space complaxity-: O(1)
     */

    public static void insertionSort(int arr[] ,int n) {

        for (int i = 1; i < n; i++) {

            int j=i-1;
            int x=arr[i];

            while (  j>-1 &&  arr[j]>x) {

                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=x;
        }
    }

    public static void main(String[] args) {

        int arr[]= {3,5,2,9,6,7,4,5,8};


        insertionSort(arr,arr.length);

        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
}
