class Solution {
    public String minWindow(String s, String t) {
        int m=s.length(),n=t.length();
        int [] freq=new int [256];

        int left=0,sIndex=-1,minLen=Integer.MAX_VALUE,count=0;

        for(int i=0;i<n;i++){
            freq[t.charAt(i)]+=1;
        }

        for(int right=0;right<m;right++){
            if(freq[s.charAt(right)]>0) count+=1;

            freq[s.charAt(right)]-=1;

            while(count==n){
                if(minLen>right-left+1){
                    minLen=right-left+1;
                    sIndex=left;
                }

                freq[s.charAt(left)]+=1;

                if(freq[s.charAt(left)]>0)count-=1;

                left++;

            }
        }
        return sIndex == -1 ? "" : s.substring(sIndex, sIndex + minLen);

    }
}
