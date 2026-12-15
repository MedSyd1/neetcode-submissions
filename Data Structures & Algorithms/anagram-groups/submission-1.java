class Solution {
    private String sort(String s){
        char[] chs = s.toCharArray();
        Arrays.sort(chs);
        return new String(chs);
    }
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String,List<String>> maps = new HashMap<>();
        List<List<String>> groups = new ArrayList<>();

        for (int i = 0 ; i < strs.length ; i++){
            if (!maps.containsKey(sort(strs[i])))
                maps.put(sort(strs[i]), new ArrayList<>());
            maps.get(sort(strs[i])).add(strs[i]);
        }
        for (List<String> group : maps.values())
            groups.add(group);
        return groups;
    }
}
