class Solution {
    public int sumBase(int n, int k) {

        // one time solve - success

        int sum = 0;
        int quotient = 1;

        while (quotient != 0){
            int remainder = n % k;
            quotient = n / k;

            sum = sum + remainder;
            n = quotient;
        }

        return sum;
        
    }
}