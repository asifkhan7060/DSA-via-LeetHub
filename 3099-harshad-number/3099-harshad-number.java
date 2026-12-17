class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {

        // one time solved - success

        int sum = 0;
        int save = x;

        while(x>0){
            int store = x % 10;
            sum = sum + store;
            x = x / 10;
        }

        if (save % sum == 0){
            return sum;
        }else{
            return -1;
        }
        
    }
}