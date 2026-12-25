class Solution {
    public boolean isUgly(int n) { //60 = 2*2*3*5 

        // Solved by GPT

        if(n<=0){ // 60>0
            return false;
        }

        while(n%2==0){ // 60/2=30 -> 30/2=15 -> 15%2!=0
            n = n/2;
        }

        while(n%3==0){ // 15/3=5 -> 5%3!=0
            n = n/3;
        }

        while(n%5==0){ // 5/5=1 -> 1%5!=0
            n = n/5;
        }
        
        return n==1; // if n is not 1 it means will further divisible 
        
    }
}