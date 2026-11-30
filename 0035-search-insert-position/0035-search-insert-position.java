class Solution {
    public int searchInsert(int[] nums, int target) {
        int n=nums.length;
        int i;
        int result=n;
        for(i=0;i<n;i++){
            if(nums[i]==target){
                return i;

            }
            else if (nums[i] > target) {
                result = i;
                break;
            }
        }
        return result;
        
    }
}