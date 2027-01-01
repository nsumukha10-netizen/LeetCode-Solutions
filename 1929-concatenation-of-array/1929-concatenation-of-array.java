class Solution {
    public int[] getConcatenation(int[] nums) {
        int i=0;
        int n=nums.length;
        int l=n;
        int k=n;
        int []n1=new int[n];

        while(n!=0){
            n1[i]=nums[i];
            i++;
            n--;
        }
        int [] n2=new int[k+k];
        i=0;
        while(i<l){
           n2[i]=nums[i];
           i++;
          
        }
        i=nums.length;
        int j=0;
        while(i<k+k){
            n2[i]=n1[j];
            i++;
            j++;
            
        }

        return n2;
    }
}