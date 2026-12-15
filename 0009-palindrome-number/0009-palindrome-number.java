class Solution {
    public static int rev(int x){
        int rev=0;
        while(x!=0){
            int digit=x%10;
            rev=rev*10+digit;
            x=x/10;
        }
        return rev;
    }
    public boolean isPalindrome(int x) {
        int original=Math.abs(x);
        int reverse=rev(x);
        if(original==reverse){
            return true;
        }
        
        else{
            return false;
        }
    }
}