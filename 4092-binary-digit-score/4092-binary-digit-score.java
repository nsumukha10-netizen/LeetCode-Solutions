class Solution {
    public int calculateScore(int a, int b) {
        int i;
        String s1=Integer.toBinaryString(a);
        String s2=Integer.toBinaryString(b);
        int n=s1.length();
        int m=s2.length();
        int count1=0;
        int count2=0;
        for(i=0;i<n;i++){
            if(s1.charAt(i)=='1'){
                count1+=1;
            }
        } 
        for(i=0;i<m;i++){
            if(s2.charAt(i)=='1'){
                count2+=1;
            }
        } 
        if(count1>=count2){
            return count1*count2;
        }
        else
        {
            return  count2/count1;
        }
    }
}