class Solution {
    public int sumBase(int n, int k) {

        /**
              6 │ 34  <- Quotient-(34,5,0)
                ├───
              6 │  5  ──▶ Remainder: 4  (Least Significant Digit / Rightmost)
                ├───
                │  0  ──▶ Remainder: 5  (Most Significant Digit / Leftmost)

                   ▲
                   │  Read remainders from bottom to top: 54
        */

        // one time solve - success (used above diagram as reference for thinking)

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