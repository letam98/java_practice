package dsaproblem.problems.twosum;

import java.util.HashSet;

public class hsset {
    public static void main(String[] args) {
        int[] ar={3,4,2,1,8,6};

        int target=7;
        HashSet<Integer> hs=new HashSet<>();

        for (int num:ar) {
            if(hs.contains(target -num))
            {
                System.out.println(target-num+" "+num);
            }
            hs.add(num);
        }
    }
}
