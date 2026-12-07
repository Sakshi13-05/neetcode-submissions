class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dque=new ArrayDeque<>();
        int n=nums.length,j=0;
        int [] ans =new int [n-k+1];
        for(int i=0;i<n;i++){
            if(!dque.isEmpty() && dque.getFirst()<=i-k) dque.removeFirst();

            while(!dque.isEmpty() && nums[dque.getLast()]<=nums[i]) dque.removeLast();

            dque.addLast(i);

            if(i>=k-1) ans[j++]=nums[dque.getFirst()];
        }

    return ans;
    }
}
