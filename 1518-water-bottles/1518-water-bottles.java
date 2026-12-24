class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {

        // solved via gpt

        int totalDrunk = numBottles;
        int emptyBottles = numBottles;

        while (emptyBottles >= numExchange) {

            emptyBottles = emptyBottles - numExchange; // Give empty bottles
            totalDrunk++;                              // Receive and drink 1 bottle
            emptyBottles++;                            // That bottle becomes empty
        }

        return totalDrunk;
    }
}

/*
 * Example: numBottles = 15, numExchange = 4
 *
 * Shopkeeper's offer:
 * Give 4 empty bottles and receive 1 full bottle.
 *
 * Initially, drink all 15 bottles.
 * totalDrunk = 15, emptyBottles = 15
 *
 * First Exchange:
 *
 * 1. Give 4 empty bottles to the shopkeeper.
 *    emptyBottles = 15 - 4 = 11
 *
 * 2. Receive and drink 1 new full bottle.
 *    totalDrunk = 15 + 1 = 16
 *
 * 3. After drinking, that bottle also becomes empty.
 *    emptyBottles = 11 + 1 = 12
 *
 * Repeat the same process using the while loop.
 *
 * Exchange | Empty Bottles   | Total Drunk
 * ---------|-----------------|------------
 * Initial  | 15              | 15
 * First    | 15 - 4 + 1 = 12 | 16
 * Second   | 12 - 4 + 1 = 9  | 17
 * Third    |  9 - 4 + 1 = 6  | 18
 * Fourth   |  6 - 4 + 1 = 3  | 19
 *
 * Stop: Only 3 empty bottles remain, but the
 * shopkeeper requires 4 for another exchange.
 *
 * Output: 19
 */