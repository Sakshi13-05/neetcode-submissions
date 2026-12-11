class Solution {

    long totalHour(int[] piles,int mid){
        long totalHours=0;
        for(int i=0;i<piles.length;i++){
            if(piles[i]<mid){
                totalHours+=1;
            }else{
                totalHours+=(long)Math.ceil((double)piles[i]/mid);
            }
        }
        return totalHours;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length,low=1,high=1,ans=1;
        for(int i=0;i<n;i++){
            high=Math.max(high,piles[i]);
        }

        while(low<=high){
            int mid=(low+high)/2;

            if(totalHour(piles,mid)<=h){
                ans=mid;
                high=mid-1;
            }else {
                low=mid+1;
            }
        }
        return ans;
    }
}
