class Solution {
    public static String getAnagram(String s){
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String, List<String>> groups = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            String key = getAnagram(strs[i]);

            if (!groups.containsKey(key)) {
                groups.put(key, new ArrayList<>());
            }
            groups.get(key).add(strs[i]);
        }

        List<List<String>> ans = new ArrayList<>(groups.values());
        return ans;
    }
        
    
}
