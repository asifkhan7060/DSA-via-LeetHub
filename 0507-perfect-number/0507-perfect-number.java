class Solution {
    public boolean checkPerfectNumber(int num) {

        // Easy - solved own (1 time run success)

        int sum = 0;

        for(int i=1; i<=num/2; i++){
            if(num%i==0){
                sum = sum + i;
            }
        }

        return sum==num;
        
    }
}