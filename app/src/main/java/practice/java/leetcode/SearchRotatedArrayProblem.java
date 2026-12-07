package practice.java.leetcode;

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
            else if (isLeftSideSorted(nums, left, mid)) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1; // left hand sorted, and target is in that range (i.e. < mid)
                } else {
                    left = mid + 1; // left hand sorted, but our target is outside that ranage
                }
            }

            else if (isRightSideSorted(nums, right, mid)) {
                if (target <= nums[right] && target > nums[mid]) {
                    left = mid + 1; // right hand sorted, and target is in that range (i.e. < mid)
                } else {
                    right = mid - 1; // left hand sorted, but our target is outside that ranage
                }
            }
        }
        return -1;
    }

    private boolean isLeftSideSorted(int[] nums, int left, int mid) {
        return nums[left] <= nums[mid];
    }

    private boolean isRightSideSorted(int[] nums, int right, int mid) {
        return nums[mid] <= nums[right];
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
