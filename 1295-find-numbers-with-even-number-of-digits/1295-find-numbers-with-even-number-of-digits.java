class Solution {
    public int findNumbers(int[] nums) {
        int i;
        int count=0;
        int n=nums.length;
        for(int num:nums){
          if(Iseven(num)){
            count++;
          }
         
        }
         return count;
    }    
          Boolean Iseven(int num){
            int number=isdigit(num);
            if(number%2==0){
                return true ;
            }
            return false; 
          }
          int isdigit(int num){
            int count1=0;
            while(num>0){
                num=num/10;
                count1++;
            }
            return count1;
          }

        
    
}