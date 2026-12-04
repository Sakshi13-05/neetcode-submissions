class Solution {
    public int maxArea(int[] heights) {
        int left=0,right=heights.length-1,maxheight=0;

        while(left<right){
            int minheight=Math.min(heights[left],heights[right]);
            int currentheight=minheight*(right-left);

            maxheight=Math.max(maxheight,currentheight);

            if(heights[left]>=heights[right]){
                right--;
            }else{
                left++;
            }
        }
        return maxheight;
    }
}
