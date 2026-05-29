package practicestream.palindrome;

public class test2 {
    public static void main(String[] args) {
        int[] arr={1,2,2,1,7};

        int left=0;
        int right=arr.length-1;

        boolean isStatus=true;
        while (left < right)
        {
            if(arr[left] != arr[right])
            {
               isStatus=false;
               break;
            }
            left++;
            right--;
        }

        System.out.println(isStatus ? "pal":"not pali");
    }


}
