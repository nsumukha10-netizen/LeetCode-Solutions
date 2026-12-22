class Solution {
    public int singleNumber(int[] nums) {
      int result =0;
      int i;
      int n=nums.length;
      for(i=0;i<n;i++){
        result^=nums[i];
      }
      return result;
     
        
    }
}