class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int i;
        int n=nums.length;
        List<Integer>list=new ArrayList<>();
        Arrays.sort(nums);
        int j=0;
        for(i=0;i<n;i++){
            if(nums[i]==target){
               list.add(i);
               j++;
              // break;
            }
           
        }
        return list ;
    }
}