class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> temp;
        int n=nums.length;
        Arrays.sort(nums);

        for(int z=0;z<n;z++){
            if(z!=0 && nums[z]==nums[z-1]) continue;

            int x=z+1,y=n-1;

            while(x<y){
                if(nums[x]+nums[y]<(-nums[z])) x++;
                else if(nums[x]+nums[y]>(-nums[z])) y--;
                else{
                    temp=new ArrayList<>(List.of(nums[x],nums[y],nums[z]));
                    list.add(temp);
                    x++;
                    y--;

                    while(x<y && nums[x]==nums[x-1]) x++;
                    while(x<y && nums[y]==nums[y+1]) y--;
                }
            } 
        }
        return list;
    }
}
