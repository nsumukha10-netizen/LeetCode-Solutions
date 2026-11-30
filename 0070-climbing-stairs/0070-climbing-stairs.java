class Solution {
    public int climbStairs(int n) {
        int i;
        if(n<=2){
            return n;
        }
        int p2=1;
        int p1=2;
        int res=0;
        for(i=3;i<=n;i++){
             res=p1+p2;
            p2=p1;
            p1=res; 
        }
        return res;
        
    }
}