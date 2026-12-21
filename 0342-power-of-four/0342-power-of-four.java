class Solution {
    public boolean isPowerOfFour(int n) {

        // same as power of 2 way
        
        if(n<=0){
            return false;
        }

        while(n > 1){
            if(n % 4!=0){
                return false;
            }
            n = n / 4;
        }

        return true;
    }
}