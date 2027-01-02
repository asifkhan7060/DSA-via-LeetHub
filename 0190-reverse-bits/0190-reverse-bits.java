class Solution {
    public int reverseBits(int n) {

        // Almost Solved by Own with some help

        List<Integer> list = new ArrayList<>();

        if (n % 2 != 0) {
            list.add(1);
        }else{
            list.add(0);
        }

        while (n > 1) {   // to prevent last remainder
            int newno = n / 2;

            if(newno % 2 != 0){
                 list.add(1);   
            }else{
                list.add(0);
            }
            
            n = newno;
        }

        while (list.size() < 32) { // I forgot that its ask for 32 bit
            list.add(0);
        }

        Integer n1 = list.size() - 1; // it starts from 2 raise to 0 so it need -1
        Integer result = 0;

        for(int i=0; i<list.size(); i++){
            int twoRaisetoPower = (int) Math.pow(2,n1); // typecast can't be Integer
            int process = list.get(i) * twoRaisetoPower;
            result = result + process;
            n1--;
        }

        return result;
        
    }
}