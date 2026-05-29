package dsaproblem.problems.twosum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class twoSum {
    public static void main(String[] args) {
        int[] sumOfPain={1,2,3,4,5,6,7,8};
        int target=10;
        List<int[]> a= sumOfPairAdd(sumOfPain,target);
       for(int[] data:a)
       {
           System.out.println(Arrays.toString(data));
       }
    }

    private static List<int[]> sumOfPairAdd(int[] sumOfPain, int target) {
        int left=0;
        int righ=sumOfPain.length-1;
         List<int[]> data=new ArrayList<>();

        while (left < righ) {
            int sum=sumOfPain[left]+sumOfPain[righ];
            if (sum == target) {
                data.add(new int[]{left + 1, righ + 1});
                left++;
                righ--;
            } else if (sum < target) {
                left++;
            } else {
                righ--;
            }
        }
        return data;
    }
}
