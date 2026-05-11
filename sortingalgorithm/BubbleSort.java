package sortingalgorithm;
//Array already sorted → no swap → break   Not Adaptive
public class BubbleSort {
    public static void main(String[] args) {
        int arr[] ={23,45,1,22,12,67};

        bubbleSort(arr);
        printArray(arr);
    }

    private static void printArray(int[] arr) {
        for (int data:arr) {
            System.out.print(" "+data);
        }
        System.out.println();
    }

    //73 23 55 23 12 13 6 - 0 =6
    private static void bubbleSort(int[] arr) {
        boolean swapped;
        for(int i=0;i<arr.length-1;i++)
        {
            swapped=false;
            for(int j=0;j<arr.length-i-1;j++)
            {
                if(arr[j] > arr[j+1])
                {
                   int temp=arr[j];
                   arr[j]=arr[j+1];
                   arr[j+1]=temp;
                   swapped=true;
                }
            }
            if (swapped ==false)
            {
                break;
            }
        }
    }
}
