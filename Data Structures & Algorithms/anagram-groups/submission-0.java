class Solution {
    public boolean check_anagrams(String s1, String s2) {
        int[] slots = new int[26];

        if (s1.length() != s2.length())
            return false;
        for (int i = 0; i < s1.length(); i++) slots[s1.charAt(i) - 'a'] += 1;
        for (int i = 0; i < s2.length(); i++) slots[s2.charAt(i) - 'a'] -= 1;
        for (int i = 0; i < slots.length; i++)
            if (slots[i] != 0)
                return false;
        return true;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> anagrames_groups = new ArrayList<>();
        List<String> currentList = new ArrayList<>();
        List<String> tempList = new ArrayList<>();
        int i = 0;
        int j = 0;

        for (int k = 0; k < strs.length; k++) currentList.add(strs[k]);
        System.out.println(currentList.size());

        while (i < currentList.size()) {
            j = i + 1;
            while (j < currentList.size()) {
                if (check_anagrams(currentList.get(i), currentList.get(j))) {
                    tempList.add(currentList.get(j));
                    currentList.remove(j);
                    j--;
                }
                j++;
            }
            // i create a new one cause clear will clear also the existed one in the anagrames_groups
            tempList.add(currentList.get(i));
            List<String> newtempList = new ArrayList<>();
            newtempList.addAll(tempList);
            currentList.remove(i);
            anagrames_groups.add(newtempList);
            tempList.clear();
            i = 0;
        }

        return anagrames_groups;
    }
}
