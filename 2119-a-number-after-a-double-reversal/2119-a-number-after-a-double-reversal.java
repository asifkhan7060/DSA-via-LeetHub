class Solution {
    public boolean isSameAfterReversals(int num) { //526

        // Solved by own with one line help via gpt

        int reversed1 = 0; 
        int reversed2 = 0;
        int save = num;
        boolean set = false;

        while(num>0){
            int store = num % 10;
            reversed1 = reversed1 * 10 + store; // help req
            num = num / 10;
        }

        while(reversed1>0){
            int store = reversed1 % 10;
            reversed2 = reversed2 * 10 + store;
            reversed1 = reversed1 / 10;
        }

        if(reversed2 == save){
            set = true;
        }

        return set;
                  
    }
}