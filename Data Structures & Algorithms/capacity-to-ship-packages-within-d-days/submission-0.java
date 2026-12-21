class Solution {
    public int shipWithinDays(int[] weights, int days) {
        // if(weights.length <= days){
        //     return -1;
        // }
        //Arrays.sort(weights);
        int low = 0;
        int high = 0;
        for(int i =0;i<weights.length;i++){
            high += weights[i];
            low = Math.max(low,weights[i]);
        }
        while(low <= high){
            int mid = low + (high -low)/2;
            if(ispossible(weights,days,mid)){
                high = mid -1;
            }
            else{
                low = mid +1;
            }
        }
        return low;
    }
    public boolean ispossible(int[] weights, int days, int mid){
        int sum = 0;
        int day = 1;
        for(int w : weights){
            if(sum + w > mid){
                day++;
                sum = 0;
            }
            sum += w; 
        }
        return day <= days;
    }
}