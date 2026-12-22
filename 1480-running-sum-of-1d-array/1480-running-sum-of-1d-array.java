class Solution {
    public int[] runningSum(int[] nums) {
        int pre = 0;
        int[] res = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            res[i] = nums[i]+ pre;
            pre = pre+nums[i];

        }
        return res;
    }
}