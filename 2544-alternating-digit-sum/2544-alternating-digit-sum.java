class Solution {
    public int alternateDigitSum(int n) { //111

        // One time solve - success (but wrong ans for some value)

        int negValue = -1;
        int posValue = 1;
        int sum = 0;
        int count = 0; 
        int temp = n;

        // Count the number of digits - gpt help
        while (temp > 0) {
            count++;
            temp = temp / 10;
        } 

        while(n>0){
            int store = n % 10;

            if(count % 2 == 0){
                store = store * negValue;
            }else{
                store = store * posValue;
            }

            sum = sum + store;
            n = n / 10;
            count--;
        }

        return sum;
        
    }
}