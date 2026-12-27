class Solution {
    public int lengthOfLongestSubstring(String s) {
        int longest = 0;
        Set<Character> seen = new HashSet<>();
        int l = 0;
        int currentLength = 0;
        for (int r = 0; r < s.length(); r++) {
            if (!seen.contains(s.charAt(r))) {
                seen.add(s.charAt(r));
                currentLength++;
            } else {
                longest = Math.max(longest, currentLength);
                while (seen.contains(s.charAt(r))) {
                    seen.remove(s.charAt(l));
                    l++;
                    currentLength--;
                }
                seen.add(s.charAt(r));
                currentLength++;
            }
        }
        return Math.max(currentLength, longest);
    }
}
