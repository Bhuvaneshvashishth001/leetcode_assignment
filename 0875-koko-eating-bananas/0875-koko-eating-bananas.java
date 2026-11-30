class Solution {
    public boolean isPossible(int piles[],int mid,int hr){
        double count = 0;
        for(int i=0;i<piles.length;i++){
            count += Math.ceil((double)piles[i]/mid);
        }
        return count<=hr;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        for(int i=0;i<piles.length;i++){
            high = Math.max(high,piles[i]);
        }
        int ans = high;
        while(low <= high){
            int mid = low+(high-low)/2;
            if(isPossible(piles,mid,h)){
                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }
}