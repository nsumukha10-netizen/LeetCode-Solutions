class Solution {
    public int characterReplacement(String s, int k) {
       int[]hash=new int[26];
       int left=0;
       int maxLen=0;
       int maxfreq=0;
       int right;

       for(right=0;right<s.length();right++){
           //int[]hash=new int[26];
           hash[s.charAt(right)-'A']++;

           maxfreq=Math.max(maxfreq, hash[s.charAt(right)-'A']);

           while((right-left+1)-maxfreq >k){
            hash[s.charAt(left)-'A']--;
            left++;
           }
           maxLen=Math.max(maxLen,right-left+1);


       }

       return maxLen;
        
    }
}