class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0;
        int totalCost = 0;

        for(int num : gas){
            totalGas += num;
        } 

        for(int num : cost){
            totalCost += num;
        } 

        if(totalGas < totalCost){
            return -1;
        }

        int start =0;
        int costTotal =0;

        for(int i =0; i<gas.length; i++){
            costTotal += (gas[i]-cost[i]);

            if(costTotal<0){
                costTotal = 0;
                start = i+1;
            }
        }

        return start;
    }
}