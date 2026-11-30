class Solution {
    public int rob(int[] nums) {
        int prev = 0;
        int prev2 = 0;

        for (int i = 0; i < nums.length; i++) {
            int take = nums[i] + prev2;
            int notTake = prev;

            int curr = Math.max(take, notTake);

            prev2 = prev;
            prev = curr;
        }

        return prev; 
    }
}