class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>st= new Stack<>();
        for(String t:tokens){
            if((t.equals("+")) || (t.equals("-"))|| (t.equals("*")) || (t.equals("/")) ){
                int b =st.pop();
                int a=st.pop();
                int val=0;

                if(t.equals("+")){
                    val=a+b;
                }
                else  if(t.equals("-")){
                    val=a-b;
                }
                else  if(t.equals("*")){
                    val=a*b;
                }
                else
                {
                    val=a/b;
                }

                st.push(val);
            } else{
                 st.push(Integer.parseInt(t));
            }
        }
        return st.peek();
        
    }
}