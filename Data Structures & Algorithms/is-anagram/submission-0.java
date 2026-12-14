class Solution {

    // 
    public boolean isAnagram(String s, String t) {
        
        // fixed size array because the lower case characters are 26 
        // and each letter should be represented by a slot 
        
        int [] slots = new int[26];
        
        if (s.length() != t.length()) return false;
        for (int i = 0 ; i < s.length() ; i++) slots[s.charAt(i) - 'a'] += 1; 
        for (int i = 0 ; i < t.length() ; i++) slots[t.charAt(i) - 'a'] -= 1;
        
        for (int i = 0 ; i < slots.length ; i++) 
            if (slots[i] != 0) return false;
        return true;
    }
}
