class Solution {
    public int countOdds(int low, int high) {

        // one time solve - by own (time exceed after submission)
        // Time Limit Exceeded - low = 0 and high =1000000000

        // int i = low;
        // int count = 0;

        // while(i<=high){

        //     if( i%2 != 0 ){
        //         count++;
        //     }

        //     i++;
        // }

        // return count;


        // Solve without loop - by gpt
        int count = 0;

        count = (high + 1) / 2 - low / 2;

        return count;

        //    Question	                         Formula
        // Count odd numbers	       (high + 1) / 2 - low / 2
        // Count even numbers	       high / 2 - (low - 1) / 2
        
    }
}