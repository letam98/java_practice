package recursion;

public class BinarySearch {
    public static void main(String[] args) {
        int a[]={1,3,5,6,7,9};
        int target=6;
        int res= binarySearch(a,target,0,a.length);
        System.out.println(res);
    }

    private static int binarySearch(int[] a, int target, int start, int end) {

        if(start > end)
        {
            return -1;
        }
        int mid= start + (end - start) / 2;
        if(a[mid] == target)
        {
            return mid;
        }

        if(a[mid] > target)
        {
           return binarySearch(a,target,start,mid + 1);
        }else {
           return binarySearch(a,target,mid-1,end);

        }

    }
}
