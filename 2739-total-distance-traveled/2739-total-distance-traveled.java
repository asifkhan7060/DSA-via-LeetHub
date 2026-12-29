class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {

        // Success with fixing small mistakes via help of gpt

        int result = 0;

        if(mainTank<5){
            return mainTank * 10;
        }

        int i = 1;

        while(mainTank>0){
            result = result + 10;
            if(i % 5 == 0 && additionalTank > 0){
                additionalTank--;
                mainTank++;
            }

            i++;
            mainTank--;
        }

        return result;
               
    }
}