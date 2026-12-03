class Solution {
    public int characterReplacement(String s, int k) {
        int left=0,highFreq=0,maxlen=0;
        HashMap<Character,Integer>map=new HashMap<>();

        for(int right=0;right<s.length();right++){
            char rightChar=s.charAt(right);
            map.put(rightChar,map.getOrDefault(rightChar,0)+1);

            highFreq=Math.max(highFreq,map.get(rightChar));

            int replace=(right-left+1)-highFreq;

            while(replace>k){
                char leftChar=s.charAt(left);
                map.put(leftChar,map.get(leftChar)-1);

                highFreq=Math.max(highFreq,map.get(leftChar));
                left++;

                replace=(right-left+1)-highFreq;
                
            }
            maxlen=Math.max(maxlen,right-left+1);

        }
        return maxlen;
    }
}
