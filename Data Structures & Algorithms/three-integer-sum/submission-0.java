

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        
        // 1. Sort the array first
        Arrays.sort(nums);
        
        for (int i = 0; i <= n - 3; i++) {
            // Skip duplicate values for the first element
            if (i != 0 && nums[i - 1] == nums[i]) continue;
            
            int j = i + 1, k = n - 1;
            
            // 2. Loop while the two pointers haven't crossed
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                
                if (sum > 0) {
                    k--;
                } else if (sum < 0) {
                    j++;
                } else {
                    ans.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                    
                    // 3 & 4. Skip duplicates using == and compare k with k + 1
                    while (j < k && nums[j - 1] == nums[j]) j++;
                    while (j < k && nums[k] == nums[k + 1]) k--;
                }
            }
        }
        
        return ans;
    }
}
