class Solution {
    public int[] findErrorNums(int[] nums) {
        int[]ans=new int[2];
        Arrays.sort(nums);
        int i;
        int n=nums.length;
        for(i=0;i<n;i++){
            if (i > 0 && nums[i] == nums[i - 1]) {
                ans[0] = nums[i];
                break;
            }
        }
        
        int expected = 1;

        for (i = 0; i < n; i++) {
            if (nums[i] == expected) {
                expected++;
            }
        }

        ans[1] = expected;
        return ans;
        
    }
}