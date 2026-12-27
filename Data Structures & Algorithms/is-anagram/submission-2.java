class Solution {
    public boolean isAnagram(String s, String t) {
        // if number of characters is not equal, return false

        if (s.length() != t.length()) {
            return false;
        }

        // for each string keep a count of each character then compare equality of counts
        int[] sCount = new int[26];
        int[] tCount = new int[26];
        for (int i = 0; i < s.length(); i++) {
            sCount[s.charAt(i) - 'a']++;
            tCount[t.charAt(i) - 'a']++;
            // sCount.put(s.charAt(i), sCount.getOrDefault(s.charAt(i), 0) + 1);
            // tCount.put(t.charAt(i), tCount.getOrDefault(t.charAt(i), 0) + 1);
        }

        for (int i = 0; i < 26; i++) {
            if (sCount[i] != tCount[i]) {
                return false;
            }
        }

        // char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        // for (char c : alphabet) {
        //     if (sCount.get(c) != tCount.get(c)) {
        //         return false;
        //     }
        // }

        return true;
    }
}
