class Solution {
    public int countDigits(int num) {

        // One time solve by own - success

        int store = num;
        int count = 0;

        while(num>0){

            int digit = num % 10;
            
            if (store % digit == 0){ // like even formula
                count++;
            }

            num = num / 10;
        }
        
        return count;
    }
}