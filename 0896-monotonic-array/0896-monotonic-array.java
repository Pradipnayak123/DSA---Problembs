class Solution {
    public boolean isMonotonic(int[] nums) {
        int n = nums.length;
        boolean isDecreasing = nums[0] >= nums[n - 1];

        for (int i = 0; i < n - 1; i++) {
            if (isDecreasing) {
                if (nums[i] < nums[i + 1]) {

                    return false;
                }
            } else {
                if (nums[i] > nums[i + 1]) {
                    return false;
                }
            }
        }
        return true;
    }
}