class Solution {
    public int addDigits(int num) {

        // Success by 0ms - gpt

        return 1 + (num - 1) % 9; // Digital Root formula.



        // Success by 2ms - updated my code via gpt

        // int result = num;

        // while (num > 9) {

        //     int sum = 0;

        //     while (num > 0) {
        //         int store1 = num % 10;
        //         sum = sum + store1;
        //         num = num / 10;
        //     }

        //     if (sum > 9) {
        //         num = sum;
        //     } else {
        //         result = sum;
        //         break;
        //     }
        // }

        // return result;

        


        // solved by own but it solves only 2 digit input - unsuccess for 3 digit

        // int result = 0;

        // while (num >= 0 && num < 100) {

        //     int store1 = num % 10;
        //     num = num / 10;
        //     int store2 = num % 10;
        //     int sum = store1 + store2;

        //     if (sum > 9) {
        //         num = sum;
        //     } else {
        //         result = sum;
        //         break;
        //     }

        // }

        // return result;

    }
}