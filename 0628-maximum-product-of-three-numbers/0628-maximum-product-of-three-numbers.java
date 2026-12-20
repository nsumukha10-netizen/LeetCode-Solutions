class Solution {
    public int maximumProduct(int[] nums) {
        int i;
        int k=3;
        int n=nums.length;
        Arrays.sort(nums);
        int product=1;
        
        for (i = n - 1; i >= n - k; i--) {
            product *= nums[i];
        }

        int maxProd = product;

        int left = 0;
        int right = n - 1;

        product = nums[0] * nums[1] * nums[n - 1];
            maxProd=Math.max(maxProd,product);
        
        
        return maxProd; 
    }
}