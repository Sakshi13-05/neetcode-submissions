class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded=new StringBuilder();
        for (String item:strs){
            encoded.append(item.length()).append("#").append(item);
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded=new ArrayList<>();

        int i=0,j=0;
        while(i<str.length()){
            int delimitIndex=str.indexOf('#',i);
            int len=Integer.parseInt(str.substring(i,delimitIndex));

            int start = delimitIndex + 1;
            int end = start + len;
            

            decoded.add(str.substring(start,end));
            i=end;
        }
        return decoded;
    }
}
