public class 搜索插入位置35 {
    /**
     * 给定一个排序数组和一个目标值，在数组中找到目标值，并返回其索引。如果目标值不存在于数组中，返回它将会被按顺序插入的位置。
     *
     * 请必须使用时间复杂度为 O(log n) 的算法。
     *
     *
     *
     * 示例 1:
     *
     * 输入: nums = [1,3,5,6], target = 5
     * 输出: 2
     * @param args
     */
    public static void main(String[] args) {
        int[] nums = {-1,0,3,5,9,12};

        int target = 2;

        System.out.println(getTarget(nums, target));
    }


    private static int getTarget(int[] nums, int target) {
        int left = 0, right = nums.length - 1, middle = (left + right) / 2;
        while (left < right) {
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


        if (nums[middle] == target) {
            return middle;
        } else if (nums[middle] < target) {
            return middle + 1;
        } else {
            return (middle - 1) < 0 ? 0 : middle;
        }
    }
}
