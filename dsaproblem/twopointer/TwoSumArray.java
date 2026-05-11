//package dsaproblem.twopointer;
//
//import java.util.Arrays;
//
//public class TwoSumArray {
//    public static int[] sum(int[] numbers, int target)
//    {
//       int left=0;
//       int right=numbers.length - 1;
//       int[] res=new int[2];
//       while (left < right)
//       {
//           int sum =numbers[left] + numbers[right];
//
//           if(sum == target)
//           {
//               res[0]=left+1;
//               res[1]=right+1;
//               return res;
//           }else if(sum < target)
//           {
//               left++;
//           }else {
//               right--;
//           }
//       }
//        return res;
//    }
//
//    public static void main(String[] args) {
//        int [] num={1,3,5,6,7,8,9,10};
//        int target=11;
//     int[]  result =  sum(num,target);
//
//        System.out.println(Arrays.toString(result));
//
//    }
//
//}
package dsaproblem.twopointer;

import java.util.*;

public class TwoSumArray {

    public static List<int[]> sum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        List<int[]> result = new ArrayList<>();

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                result.add(new int[]{left + 1, right + 1});
                left++;
                right--; // ✅ move both to find next pair
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] num = {1, 2, 3, 4, 7, 8, 9};
        int target = 11;

        List<int[]> pairs = sum(num, target);

        for (int[] pair : pairs) {
            System.out.println(Arrays.toString(pair));
        }
    }
}