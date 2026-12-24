class Solution {
    public int maxBottlesDrunk(int numBottles, int numExchange) {

        // same like 1518 just added numExchange++;

        int totalDrunk = numBottles;
        int emptyBottles = numBottles;

        while (emptyBottles >= numExchange) {

            emptyBottles = emptyBottles - numExchange; // Give empty bottles
            totalDrunk++;                              // Receive and drink 1 bottle
            emptyBottles++;                            // That bottle becomes empty
            numExchange++;                             // Increase requirement
        }

        return totalDrunk;
        
    }
}