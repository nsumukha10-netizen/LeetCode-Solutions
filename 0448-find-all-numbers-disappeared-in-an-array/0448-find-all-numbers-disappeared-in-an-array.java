class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
      
        Arrays.sort(nums);
        int n=nums.length;
        int i;
        int j=0;
        List<Integer>arr=new ArrayList<>();
        for(i=1;i<=n;i++){
            while(j<n&& nums[j]<i){
                j++;
            }
            if(j<n&& nums[j]==i){
                j++;
            }
            else
            {
                arr.add(i);
            }
        }
        return arr;
    }
}