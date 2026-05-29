package practicestream.series.numeric;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class pairOFSume {
    public static void main(String[] args) {
        int[] a={1,2,4,3,5,6,7,8,9};
        int target=5;
       List<int[]>  data = pairOfSum(a,target);

        for (int[] d:data) {
            System.out.println(Arrays.toString(d));
        }

    }

    private static List<int[]> pairOfSum(int[] a, int target) {
        Arrays.sort(a);
        int left=0;
        int right=a.length-1;

        List<int[]> data=new ArrayList<>();

        while (left < right) {
            int sum= a[left] +a [right];

            if (sum == target) {
                data.add(new int[]{left+1, right+1});
                left++;
                right--;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
return data;
    }
}
