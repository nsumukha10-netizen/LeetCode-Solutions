class Solution {
    public int minEatingSpeed(int[] piles, int h) {
       int start=1;
       int end=0;
       int i;
      
       for(i=0;i<piles.length;i++){
         end=Math.max(end,piles[i]);
       }

      
       int ans=end;
       while(start<=end){
          int mid=(start+end)/2;

          long  total=0;
          for(i=0;i<piles.length;i++){
            total+=(piles[i]+(long)mid-1)/mid;
          }
          if(total<=h){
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