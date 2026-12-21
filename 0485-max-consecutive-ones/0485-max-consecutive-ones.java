class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i;
        int n=nums.length;
        int count=0;
        int maxCount=0;
        for(i=0;i<n;i++){
           if(nums[i]==1){
            count+=1;
            maxCount=Math.max(count,maxCount);
           }
           else{
            count=0;
           }
        }
        return maxCount;
        
    }
}