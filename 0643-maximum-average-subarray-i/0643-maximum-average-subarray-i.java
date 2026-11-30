class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int i;
        int n=nums.length;
        int sum=0;
      for(i=0;i<k;i++){
         sum+=nums[i]; 
      }
      int maxSum=sum;
      int left=0;
      int right=k-1;
      int maxLen=0;
      while(right<n-1){
        sum-=nums[left];
        left++;
        right++;
        sum+=nums[right];
        maxSum=Math.max(maxSum,sum);

      }

      return (double)maxSum/k;


        
    }
}