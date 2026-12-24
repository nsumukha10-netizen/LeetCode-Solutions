class Solution {
    public int maximumWealth(int[][] accounts) {
        int i,j;
        int result=0;
        int n=accounts.length;
        for(i=0;i<n;i++){
            int sum=0;
            for(j=0;j<accounts[i].length;j++){
                 sum+=accounts[i][j];
                 result=Math.max(sum,result);
            }
            
        }

        return result;
    }
}