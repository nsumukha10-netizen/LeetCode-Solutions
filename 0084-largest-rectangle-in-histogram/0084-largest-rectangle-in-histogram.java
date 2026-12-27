class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int i;
        Stack<Integer>st=new Stack<>();
        int maxArea=0;
        for(i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>heights[i]){
                int element=st.pop();

                int nse=i;
                int pse=st.isEmpty()?-1:st.peek();
                maxArea=Math.max(maxArea,heights[element]*(nse-pse-1));


            }
            st.push(i);
        }
       


        while(!st.isEmpty())
        {
                    int element=st.pop();

                    int nse=n;
                    int pse=st.isEmpty()?-1:st.peek();
                    maxArea=Math.max(maxArea,heights[element]*(nse-pse-1)); 
        }
   
        return maxArea;
        
    }
}