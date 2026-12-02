class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
    // List<Integer>[] buckets=new ArrayList<>(nums.length+1);
    List<Integer>[] buckets=new List[nums.length+1];
	HashMap<Integer,Integer> map=new HashMap<>();
    int [] ans=new int[k];
    int index=0;
	
	for(int x:nums){
		map.put(x,map.getOrDefault(x,0)+1);
	}

    for(int i=0;i<buckets.length;i++){
        buckets[i]=new ArrayList<>();
    }
	
	map.forEach((key,value)->{
        buckets[value].add(key);
    });
    
    
    for(int i=buckets.length-1;i>=0 && index<k ;i--){
        for(int num:buckets[i]){
            ans[index]=num;
            index++;
            }
        }
    return ans;
    }
}
