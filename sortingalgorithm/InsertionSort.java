package sortingalgorithm;

//sorted and unsorted array
//assume first element is sorted and starting from 1 then comapare previous and swap
public class InsertionSort {
    public static void main(String[] args) {
        int arr[]={78,44,12,19,67,34};
        insertionSort(arr);
        printInsertion(arr);
    }

    private static void printInsertion(int[] arr) {
        for (int n:arr
             ) {
            System.out.print(" "+n);
        }
        System.out.println();
    }
     //j=i-1    key
    // 73       23            12 34 67
    //  j=j-1 = 23         arr[j+1] =73
    //arr[j(-1)+1] =0
    private static void insertionSort(int[] arr) {
        for (int i=1;i<arr.length;i++)
        {
            int key=arr[i];
            int j=i-1;

            while (j >=0 && arr[j] > key)
            {
               arr[j+1] = arr[j];
               j=j-1;
            }
            arr[j+1] =key;
        }
    }
}
