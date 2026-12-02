class Solution {
    public int longestConsecutive(int[] nums) {
        
        int longest=1,n=nums.length;
        if(n==0) return 0;
        HashSet<Integer> set=new HashSet<>();

        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }

        for(int x:set){
            int count=1,i=1;
            if(!set.contains(x-1)){
                while(set.contains(x+i)){
                    count+=1;
                    i+=1;
                }
            }
            longest=Math.max(longest,count);
        }
        return longest;
    }
}
