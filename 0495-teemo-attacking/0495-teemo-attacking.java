class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int c=duration;
        for(int i=1;i<timeSeries.length;i++){
            int diff=timeSeries[i]-timeSeries[i-1];
            if(diff >= duration){
                  c+=duration;
            }
            else{
                c+=diff;
            }
        }
           return c; 
    }
}