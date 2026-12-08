class Solution {
    int search(int low,int high,int[] nums,int target){
        if(low>high) return -1;
        int mid=(low+high)/2;

        if(nums[mid]==target) return mid;

        else if(nums[mid]<target) return search(mid+1,high,nums,target);

        return search(low,mid-1,nums,target);

        
        

    }
    
    public int search(int[] nums, int target) {
        int n=nums.length,low=0,high=n-1;

        return search(low,high,nums,target);
    }
}
