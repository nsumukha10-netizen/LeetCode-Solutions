class Solution {
    public boolean isAnagram(String s, String t) {
        int i;
        int[]count =new int[26];
        if(s.length()!=t.length()){
            return false;
        }
        for(i=0;i<s.length();i++){
            count[s.charAt(i)-'a']++;
           // count[t.charAt(i)-'a']--;

        }
        for(i=0;i<t.length();i++){
            count[t.charAt(i)-'a']--;
        }
        

        for(int x:count)
        {
            if(x!=0){
                return false;
            }
        }
        return true;


        
    }
}