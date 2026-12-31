class Solution {
    public int findCenter(int[][] edges) {
        int i=1;
        int n=edges.length;
        int n1=edges[0][0];
        int n2= edges[0][1];
        
            if( edges[1][0]==n1){
                 return n1;
            }
            else if(edges[1][1]==n2){
                return n2;
            }else if(edges[1][0]==n2)
            {
                return n2;
            }
            else if(edges[1][1]==n1){
                 return n1;
            }else
            {

            }
        return -1;
       
    }
}