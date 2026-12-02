class Solution {
    public int subtractProductAndSum(int n) {

        // Solved by own - not success

        // String s = String.valueOf(n); // Turns 456 into "456"

        // int resultproduct = 1;
        // int resultsum = 0;

        // for(int i=0; i<n.length; i++){

        //     int store1 = n[i];
        //     resultproduct = store1 * resultproduct;

        // }

        // for(int j=0; j<n.length; j++){

        //     int store2 = n[j];
        //     resultsum = store2 + resultsum;

        // }

        // return resultproduct - resultsum;



        // Solved by own - success (1 time)
        int resultproduct = 1;
        int resultsum = 0;

        while(n>0){

            int store1 = n % 10;
            resultproduct = store1 * resultproduct;
            resultsum = store1 + resultsum;
            n = n/10;

        }

        return resultproduct - resultsum;
        
    }
}