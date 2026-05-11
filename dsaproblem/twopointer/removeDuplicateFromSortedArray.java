package dsaproblem.twopointer;

public class removeDuplicateFromSortedArray {

    public int removeDuplicate(int[] nums) {
        int n = nums.length;
        int j = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] != nums[j - 1]) {
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }

    public static void main(String[] args) {
        removeDuplicateFromSortedArray obj = new removeDuplicateFromSortedArray();
        int[] nums = {1, 1, 2, 2, 3};
        int k = obj.removeDuplicate(nums);

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}