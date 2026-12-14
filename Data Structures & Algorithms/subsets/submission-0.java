class Solution {
    static void getSubsets(int [] nums,int index,List<Integer>temp,List<List<Integer>> ans){
        if(index>=nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[index]);
        getSubsets(nums,index+1,temp,ans);

        temp.remove(temp.size()-1);
        getSubsets(nums,index+1,temp,ans);
    }

    public List<List<Integer>> subsets(int[] nums) {
        

        List<Integer> temp=new ArrayList<>();
        List<List<Integer>> ans= new ArrayList<>();
        getSubsets(nums,0,temp,ans);

        return ans;
    }
}
