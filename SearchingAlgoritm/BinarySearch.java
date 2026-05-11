package SearchingAlgoritm;

public class BinarySearch {
    public static void main(String[] args) {
        int arr[]={12,34,46,78,86,87,90};
        int n=arr.length;
        int target=90;
        int low=0;
        int high=n;

    int index =    binarySearch(arr,low,high,target);
        System.out.println(index);
    }

    private static int binarySearch(int[] arr, int low, int high, int target) {
        while (low <= high)
        {
            int mid=low + (high - low) /2;
            if(arr[mid] == target)
            {
             return mid;
            }
            // 78 > 90 =low = mid+1;  high =mid-1;
            if (arr[mid] < target)
            {
                low =mid + 1;
            }else{
                high  =mid-1;
        }
        }
        return low;
    }
}
