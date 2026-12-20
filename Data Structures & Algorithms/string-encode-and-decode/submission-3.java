class Solution {

    public String encode(List<String> strs) {
        
        StringBuffer str = new StringBuffer();
        if (strs.size() == 0) return new String();
        for (String s : strs){
            str.append(s.length() + "#" + s);
        }
        return str.toString();
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        
        char[] chars = str.toCharArray();
        StringBuffer len = new StringBuffer();
        
        for (int i = 0 ; i < chars.length ; i++){
            

            while(chars[i] != '#') 
            {
                len.append(chars[i++]);
            }

            strs.add(str.substring(i + 1, i + 1 + Integer.parseInt(len.toString())));

            i = i + Integer.parseInt(len.toString());
            len.setLength(0);

        }

        return strs;
    }
}
