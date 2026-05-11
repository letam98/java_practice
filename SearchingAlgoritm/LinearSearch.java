package SearchingAlgoritm;

public class LinearSearch {
    public static void main(String[] args) {
        int arr[] ={23,45,12,90,67,32};
        int target =67;

      int index =  linearSearch(arr,target);
        System.out.println(index);
    }

    private static int linearSearch(int[] arr, int target) {

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] == target)
            {
                return i;
            }
        }
        return -1;
    }
}
