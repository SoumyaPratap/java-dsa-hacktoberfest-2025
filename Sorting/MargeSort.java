package Sorting;

public class MargeSort {


    /*
    time complaxity- O(n log n)
    Space Complexity- O(n)
     */

    public static void marge(int arr[],int l,int mid,int h) {

        int tempArr[]=new int[h-l+1];

        int i=l;
        int j=mid+1;
        int x=0;

        while (i<=mid && j<= h) {

            if (arr[i]<=arr[j]) {
                tempArr[x++]=arr[i++];

            }
            else {
                tempArr[x++]=arr[j++];
            }

        }

        while (i<=mid) {
            tempArr[x++]=arr[i++];
        }

        while (j<=h) {
            tempArr[x++]=arr[j++];
        }


        for (int k = 0,m=l; k < tempArr.length; k++,m++) {

            arr[m]=tempArr[k];
        }
    }




    public static  void margeSort(int arr[],int l,int h) {

        if (l>=h) {
            return;

        }


        if (l<h) {
            int	mid=(l+h)/2;

            margeSort(arr, l, mid);

            margeSort(arr, mid+1,h);

            marge(arr, l,mid, h);


        }
    }


    public static void main(String[] args) {

        int arr[]= {112,3,4,2,1,5,9,8,65};

        int n=arr.length-1;

        margeSort(arr, 0, n);


        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }

}
