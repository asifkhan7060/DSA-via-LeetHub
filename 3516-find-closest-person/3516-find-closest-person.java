class Solution {
    public int findClosest(int x, int y, int z) {

        // success - one time solve 

        int DistanceXtoZ = Math.abs(z-x);
        int DistanceYtoZ = Math.abs(z-y);

        if(DistanceXtoZ > DistanceYtoZ){
            return 2;
        }else if(DistanceXtoZ < DistanceYtoZ){
            return 1;
        }else{
            return 0;
        }

    }
}