class Solution {
    public List<String> generateParenthesis(int n) {
        List<String>list=new ArrayList<>();
        backtrack(new StringBuilder(),0,0,n,list);
        return list;
    }
        void backtrack(StringBuilder current,int open, int close,int n,List<String>list)
        {
            if(current.length()==2*n){
                list.add(current.toString());
                return ;
            }
            if(open<n){
                current.append('(');
                backtrack(current,open+1,close,n,list);
                current.deleteCharAt(current.length()-1);
            }
            if(close< open){
                current.append(')');
                backtrack(current,open,close+1,n,list);
                current.deleteCharAt(current.length()-1);
            }

          
        }
    
}    