class Solution {
    public int countEven(int num) {

        // success by own (took too much time but solved)

        // for 12 

        int count = 0;

        // 1-9

        for (int i = 1; i <= 9 && i <= num; i++){
            if (i % 2 == 0) {
                count++;
            }
        }

        // 10-12

        for (int i = 10; i <= num; i++) {

            int temp = i;
            int sum = 0;

            while (temp > 0) {
                int digit = temp % 10;
                sum = sum + digit;
                temp = temp / 10;
            }

            if (sum % 2 == 0) {
                count++;
            }

        }

        return count;

    }
}