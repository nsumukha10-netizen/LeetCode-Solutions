class Solution {
    public boolean isPalindrome(int x) {
      String s=String.valueOf(x);
      int[]arr= new int[s.length()];
      int i;
      for(i=0;i<s.length();i++){
        arr[i]=s.charAt(i)-'0';
      }
      int left=0;
      int right=s.length()-1;
      while(left<right){
        if(arr[left]!=arr[right]){
            return false;
        }
        left++;
        right--;
      }
      return true;
    }    
}