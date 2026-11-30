class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i;
        int n=s.length();
        int[] hash=new int[256];
        for(i=0;i<256;i++){
           hash[i]=-1;
        }
        int left=0;int right=0;
        int maxLen=0;

        while(right<n){
            char ch=s.charAt(right);
           // Hash[] hash=new Hash[26];
            if(hash[ch]!=-1)
            {
                left=Math.max(left,hash[ch]+1);

            }
            hash[ch]=right;
            maxLen=Math.max(maxLen,right-left+1);
            right++;

        }

        return maxLen;
        
    }
}