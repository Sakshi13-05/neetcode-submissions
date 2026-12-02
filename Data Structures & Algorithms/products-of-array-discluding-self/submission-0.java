class Solution {
    public int[] productExceptSelf(int[] nums) {
        int []prefix=new int [nums.length];
        int []ans=new int [nums.length];

        int prefixPdt=1,suffixPdt=1;
        
        prefix[0]=prefixPdt;
        

        for(int i=1;i<nums.length;i++){
            prefixPdt*=nums[i-1];
            prefix[i]=prefixPdt;
        }
        ans[nums.length-1]=suffixPdt*prefix[nums.length-1];

        for(int i=nums.length-2;i>=0;i--){
            suffixPdt*=nums[i+1];
            ans[i]=suffixPdt*prefix[i];
        }
        return ans;
    }
}  
