class Solution {
    public boolean isPerfectSquare(int num) {

        int i;
         for(i = 1; i <= num / i; i++) {
            if(i != 0 && num == i * i) {
               return true;
            }
        }
       return false; 
    }
}