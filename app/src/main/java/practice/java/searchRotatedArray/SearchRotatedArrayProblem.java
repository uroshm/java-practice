package practice.java.searchRotatedArray;

public class SearchRotatedArrayProblem {

    public int search(int[] nums, int target) {
        if (nums.length == 0)
            return -1;
        if (nums.length == 1)
            return (nums[0] == target) ? 0 : -1;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + ((right - left) / 2);
            if (nums[mid] == target)
                return mid;
            if (nums[mid] > nums[left] && target < nums[mid]) {
                if (target >= nums[left]) {

                } else {

                }
                right = mid;
            }
            if (mid < right && target > nums[mid]) {
                left = mid + 1;
            }
        }
        return -1;
    }
}

/*
 *
 * nums = new int[]{4, 5, 6, 7, 0, 1, 2};
 * target = 0;
 *
 * // Output: 4
 *
 */
