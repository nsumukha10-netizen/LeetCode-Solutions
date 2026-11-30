class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int left=0;
        int right=n-1;
        int maxArea=0;
        while(left<right){
            int width=right-left;
            int heights=Math.min(height[left],height[right]);
            int area=width*heights;
            maxArea=Math.max(area,maxArea);
            if(height[left] < height[right]){
                left++;
            }
            else
            {
                right--;
            }
          //maxArea=Math.max(area,maxArea);
        }
        return maxArea;
    }
}