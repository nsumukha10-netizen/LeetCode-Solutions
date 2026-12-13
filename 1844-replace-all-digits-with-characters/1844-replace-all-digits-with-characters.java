class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        int i=0;
        char [] arr=s.toCharArray();
        while(i<n){
            if(Character.isDigit(arr[i])){
               arr[i]=(char)(arr[i - 1] + (arr[i] - '0'));
            }
            i++;
        }
        return  new String (arr);
    }
}