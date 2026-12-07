class Solution {
    public int smallestEvenMultiple(int n) {

        // success by own - with 1 mistake

        int store = 0;

        for(int i=0; i<=10; i++){
            int Tempstore = n*i;

            if(Tempstore%2==0 && Tempstore%n==0 && Tempstore!=0){
                store = Tempstore; // i wrote - store = n;
                break;
            }
        }

        return store;
        
    }
}