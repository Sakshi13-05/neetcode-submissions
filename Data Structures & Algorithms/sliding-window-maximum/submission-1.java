class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dque=new ArrayDeque<>();
        int n=nums.length;
        int [] ans=new int [n-k+1];
        int j=0;
        for(int i=0;i<n;i++){
            // for index
            if(!dque.isEmpty() && dque.getFirst()<=i-k) dque.removeFirst();

            // for value
            while(!dque.isEmpty() && nums[dque.getLast()]<nums[i]) dque.removeLast();

            // expand
            dque.addLast(i);

            if(i>=k-1) ans[j++]=nums[dque.getFirst()];
            
        }
        return ans;
    }
}
