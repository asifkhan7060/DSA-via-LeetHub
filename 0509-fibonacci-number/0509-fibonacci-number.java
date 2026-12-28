class Solution {
    public int fib(int n) {

        // 0112358....

        // solved via gpt help (iterative approach)

        int first = 0;
        int second = 1;
        int sum = 0;

        if (n <= 1) {
            return n;
        }

        if (n == 2) {
            return 1;
        }

        for (int i = 2; i <= n; i++) { // 4
            sum = first + second;
            first = second;
            second = sum;
        }

        return sum;

    }
}

/*
 * Dry Run: n = 5
 *
 * i | first | second | sum       | Updated (first, second)
 * --|-------|--------|-----------|------------------------
 * 2 |   0   |   1    | 0 + 1 = 1 | (1, 1)
 * 3 |   1   |   1    | 1 + 1 = 2 | (1, 2)
 * 4 |   1   |   2    | 1 + 2 = 3 | (2, 3)
 * 5 |   2   |   3    | 2 + 3 = 5 | (3, 5)
 *
 * Output: 5
 *
 * Time Complexity  : O(n)
 * Space Complexity : O(1)
 */