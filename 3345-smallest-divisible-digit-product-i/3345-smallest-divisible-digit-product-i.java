class Solution {
    public int smallestNumber(int n, int t) { //23

        while (true) {
            int result = 1;
            int i = n;

            while (i > 0) {
                int store = i % 10;
                i = i / 10;
                result = result * store;
            }

            if (result % t == 0) {
                return n;
            } else {
                n++;
            }
        }

    }
}