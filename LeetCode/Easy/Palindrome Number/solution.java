class Solution {
    public boolean isPalindrome(int x){
        int y = x;
        int b = 0;
        while(x>0){
            int a = x%10;
            x/=10;
            b = (b*10)+a;
        }return y==b?true:false;
        
    }
}