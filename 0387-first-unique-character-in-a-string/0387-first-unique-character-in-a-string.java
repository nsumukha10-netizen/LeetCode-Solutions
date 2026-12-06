class Solution {
    public int firstUniqChar(String s) {
        int n=s.length();
        int i,j;

        for(i=0;i<n;i++){
            int first=s.charAt(i);
            boolean unique =true;
            for(j=0;j<n;j++){
                if(i!=j && s.charAt(j)==first){
                  unique=false;  
                  break;
                }
            }
            if(unique){
                return i;
            }
        }

        return -1;
    }
}