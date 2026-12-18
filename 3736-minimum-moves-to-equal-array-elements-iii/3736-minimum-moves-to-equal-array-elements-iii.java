class Solution {
    public int minMoves(int[] nums) {
        int count=0;
        int n=nums.length;
        int max=nums[0];
        int i;
        

        for(i=1;i<n;i++){
            if(nums[i]>max){
               max=nums[i];
            }
        }
        for(i=0;i<n;i++){
           count+=max-nums[i];
           
        }


        
        return count;
        
    }
}