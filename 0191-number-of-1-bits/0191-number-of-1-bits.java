class Solution {
    public int hammingWeight(int n) {

        // Success - Solved by own

        int count = 0;

        if(n == 1){
            return 1;
        }

        if(n % 2 != 0){ 
            count++;
        }

        while(n != 1){
            int newno = n / 2;

            if(newno % 2 != 0){
                count++;
            }

            n = newno;
            
        }

        return count;
        
        
    }
}