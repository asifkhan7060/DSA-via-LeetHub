class Solution {
    public int passThePillow(int n, int time) {

        // success by own with one help - time calculation

        int forward = n - 1; 
        int backward = n - 1; 

        int cycle = forward + backward; // repeated unnessary cycle
        time = time % cycle; // remove cycle from total time

        if (n > time) {
            return time + 1;
        }

        if (n <= time) {
            int increment = (time - n) + 1;
            return n - increment;
        }

        return -1;

        // Why time calculation?

        /* Ans via dry run -
        * For n = 3, time = 6:
        *
        * Forward  : 1 → 2 → 3 (2 seconds)
        * Backward : 3 → 2 → 1 (2 seconds)
        *
        * Complete cycle = (n - 1) + (n - 1)
        *                = n + n - 2 = 4 seconds
        *
        * After every complete cycle, the pillow returns to person 1.
        * So, ignore completed cycles using modulo.
        *
        * time = time % cycle = 6 % 4 = 2
        *
        * Remaining journey: 1 → 2 → 3
        * Answer: 3
        */


        // Solved by own - runs success and passed half testcase but fails for more direction count.. 

        /*
        if(n>time) return time + 1;

        if(n<=time){
            int increment = (time - n) + 1;
            return n - increment;
        }

        return -1;
        */
    }
}