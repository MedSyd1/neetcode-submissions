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

        for (int i = 0 ; i < chars.length ; i++){
            System.out.print(chars[i]);
            // 5 # H e l l o 5 # W o r l d 
            StringBuffer len = new StringBuffer();

            while(chars[i] != '#') 
            {
                len.append(chars[i++]);
            }
            System.out.println("the first index " + (i + 1));
            System.out.println("the last index : " + (i + 1 + Integer.parseInt(len.toString())));
            strs.add(str.substring(i + 1, i + 1 + Integer.parseInt(len.toString())));
            System.out.println(strs.get(strs.size() - 1));

            i = i + Integer.parseInt(len.toString());
            System.out.println(i);
            len.setLength(0);

        }

        return strs;
    }
}
