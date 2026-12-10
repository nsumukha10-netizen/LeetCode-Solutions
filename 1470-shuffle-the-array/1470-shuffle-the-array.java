class Solution {
    public int[] shuffle(int[] nums, int n) {
        int i,j;
        int m=nums.length;
        int[]  n1=new int [m/2];
        int[]  n2=new int [m/2];
         i=0;
          int l=n;
          int k=n;
          int f=n;
        while(l!=0){
           
            n1[i]=nums[i];
            l--;
            i++;
        }
        i=k;
        j=0;
        while(k!=0){
            
            
            n2[j]=nums[i];
            j++;
            i++;
            k--;
        }
        int g=0;
        i=0;
        j=0;
        while(i<n){
            
            nums[g]=n1[i];
            i++;
            g++;
            nums[g]=n2[j];
            j++;
            g++;
        }

        return nums;
    }
}