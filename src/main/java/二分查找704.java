
public class 二分查找704 {
    /**
     *
     *  *输入: nums = [-1,0,3,5,9,12], target = 9
     *  *输出: 4
     *  *解释: 9 出现在 nums 中并且下标为 4
     *
     * @param args
     */
    public static void main(String[] args) {
        int[] nums = {-1,0,3,5,9,12};

        int target = 2;

        int result = getTarget(nums, target);

        System.out.println(getTarget(nums, target));
    }

    private static int getTarget(int[] nums, int target) {
        int left = 0, right = nums.length - 1, middle = (left + right) / 2;
        while (left <= right) {
            if (nums[middle] == target) {
                return middle;
            }

            if (nums[middle] < target) {
                left = middle + 1;
            }

            if (nums[middle] > target) {
                right = middle - 1;
            }

            middle = (left + right) / 2;

        }

        return -1;
    }
}
