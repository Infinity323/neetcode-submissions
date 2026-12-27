class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int maxLength = 0;
        Set<Character> seen = new HashSet<>();
        for (int r = 0; r < s.length(); r++) {
            if (seen.add(s.charAt(r))) {
                maxLength = Math.max(maxLength, seen.size());
            } else {
                while (true) {
                    seen.remove(s.charAt(l));
                    l++;
                    if (seen.add(s.charAt(r))) {
                        break;
                    }
                }
            }
        }
        return maxLength;
    }
}
