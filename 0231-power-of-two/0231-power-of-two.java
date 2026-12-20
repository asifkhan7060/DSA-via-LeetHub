class Solution {
    public boolean isPowerOfTwo(int n) {

        // Solved by own with one condition help - Math.pow(2, x)<=n

        int x = 0;
        boolean set = false;

        while(Math.pow(2, x)<=n && n>0){

            if(n == Math.pow(2,x)){
                set = true;
                break;
            }else{
                x++;
            }    

        }

        return set;
        
    }
}