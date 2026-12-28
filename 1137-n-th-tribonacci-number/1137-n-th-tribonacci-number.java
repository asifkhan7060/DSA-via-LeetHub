class Solution {
    public int tribonacci(int n) {

        // Same like fibo - Problem 509 (took help from that code)

        int first = 0;
        int second = 1;
        int third = 1;
        int sum = 0;

        if (n <= 1) {
            return n;
        }

        if (n == 2) {
            return 1;
        }

        for (int i = 3; i <= n; i++) {
            sum = first + second + third;
            first = second;
            second = third;
            third = sum;
        }

        return sum;

    }
}