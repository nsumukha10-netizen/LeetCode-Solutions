class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int i;
        int n=s1.length();
        int m=s2.length();
        
        if(n>m){
            return false;
        }
        int[] count1=new int[26];
        int[] count2=new int[26];
        for(char ch:s1.toCharArray()){
            count1[ch-'a']++;
        }
        int windowsize=s1.length();
       
        for(i=0;i< windowsize;i++){
            count2[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(count1,count2)){
            return true;
        }
        for(i=windowsize;i<m;i++){
            count2[s2.charAt(i)-'a']++;
            count2[s2.charAt(i-windowsize)-'a']--;

            if(Arrays.equals(count1,count2)){
                return true;
            }
        }

        return false;
    }
}