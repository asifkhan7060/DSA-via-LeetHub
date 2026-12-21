class Solution {
    public boolean isPowerOfTwo(int n) {

        // Another way recommended - solve by own

        if(n<=0){
            return false;
        }

        while(n > 1){
            if(n % 2!=0){
                return false;
            }
            n = n / 2;
        }

        return true;


        // // Solved by own with one condition help - Math.pow(2, x)<=n

        // int x = 0;
        // boolean set = false;

        // while(Math.pow(2, x)<=n && n>0){

        //     if(n == Math.pow(2,x)){
        //         set = true;
        //         break;
        //     }else{
        //         x++;
        //     }    

        // }

        // return set;
        
    }
}