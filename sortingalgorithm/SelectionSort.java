package sortingalgorithm;
//adaptive
public class SelectionSort {
    public static void main(String[] args) {
        int arr[] ={12,32,56,43,11,90};

        selectionSort(arr);
        printArray(arr);
    }

    private static void printArray(int[] arr) {

        for(int val:arr)
        {
            System.out.print(" "+val);

        }
        System.out.println();
    }

    private static void selectionSort(int[] arr) {
        int n=arr.length;

        for(int i=0;i<n-1;i++)
        {
            int minidx=i;

            for(int j=i+1;j<n;j++)
            {
                if (arr[j] < arr[minidx])
                {
                    minidx=j;
                }

            }
            int temp=arr[i];
            arr[i]=arr[minidx];
            arr[minidx]=temp;

        }
    }



}
