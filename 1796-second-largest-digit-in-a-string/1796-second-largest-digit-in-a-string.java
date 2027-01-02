class Solution {
    public int secondHighest(String s) {
        int[] nums=new int[s.length()];
        int i;
       int  k=0;
        for(i=0;i<s.length();i++){
             if(Character.isDigit(s.charAt(i))){
                 nums[k]=s.charAt(i)-'0';
                 k++;
             }
             
        }
        boolean res=true;
        for(i=1;i<k;i++){
             if(nums[i]!=nums[0]){
                 res=false;
                 break;
             }
        }
        if(res== true){
            return -1;
        }
        int max=0;
        int second=-1;
        for(i=0;i<k;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }
        for(i=0;i<k;i++){
            if(nums[i]<max &&  second<nums[i]){
                 second=nums[i];
            }
        }
        return second;
    }
}