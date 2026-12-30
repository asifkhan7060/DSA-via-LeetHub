class Solution {
    public int totalMoney(int n) {

        // Success solved by own

        int sum = 0;
        int money = 1;
        int monday = 1;

        for(int i=1; i<=n; i++){
            sum = sum + money;
            money++; 

            if(i%7==0){
                monday++;
                money = monday;
            }
        }

        return sum;
    }
}