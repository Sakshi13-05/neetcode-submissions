class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int [] ans=new int [n];

        int leftpdt=1,rightpdt=1;

        ans[0] = 1;
        
        for(int i=1;i<n;i++){
            leftpdt=leftpdt*nums[i-1];
            ans[i]=leftpdt;
        }
        ans[n-1]=ans[n-1]*rightpdt;
        for(int i=n-2;i>=0;i--){
            rightpdt=rightpdt*nums[i+1];
            ans[i]=ans[i]*rightpdt;
        }
    return ans;    
    }
}  
