class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
        int lb=lowerbound(nums,n,target );
        if(lb==n || nums[lb]!=target)
        {
           return new int[] {-1,-1};   
        }
           
        return new int[]{lb, upperbound(nums,n,target)-1};    
    }

    public int lowerbound(int []arr, int x, int target){
        int ans=x;
        int start=0;
        int end=x-1;
        while(start<=end ) 
        {
               int mid= start+ (end-start)/2;
               if(arr[mid]>=target ){
                   ans=mid;
                  end=mid-1;
               }
               else
               {
                  start=mid+1;
               }
        }
        return ans;
    }
    public int upperbound(int []arr, int x, int target){
        int ans=x;
        int start=0;
        int end=x-1;
        while(start<=end ) {
               int mid= start+ (end-start)/2;
               if(arr[mid]>target ){
                    ans=mid;
                  end=mid-1;
               }
               else
               {
                 start=mid+1;
               }
        }
        return ans;
    }
}