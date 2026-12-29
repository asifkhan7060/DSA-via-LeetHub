class Solution {
    public boolean isThree(int n) {

        // success solved by own 

        int i = 1;
        int count = 0;

        while(n>=i){
            if(n % i == 0){
                count++;
            }

            i++;
        }

        return count==3;
        
    }
}