
public class 有序数组中第一个和最后一个位置34 {
    public static void main(String[] args) {
        int[] nums = {5,7,7,8,8,10};
        int target = 8;
        int[] ints = searchRange(nums, target);
        for (int anInt : ints) {
            System.out.println(anInt + "\n");
        }
    }


    public static int[] searchRange(int[] nums, int target) {
        int left = 0, right = nums.length - 1, middle = (left + right) / 2, first = -1, last = -1;
        while (left <= right) {
            if (nums[middle] == target) {
                first = middle;
                last = middle;
                while ((first - 1) >= 0 && nums[first - 1] == target) {
                    first--;
                }
                while ((last + 1) < nums.length && nums[last + 1] == target) {
                    last++;
                }
                break;
            }

            if (nums[middle] < target) {
                left = middle + 1;
            }

            if (nums[middle] > target) {
                right = middle - 1;
            }

            middle = (left + right) / 2;
        }

        int[] result = {first, last};

        return result;
    }
}
