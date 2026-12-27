class Solution {
            public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> s1Count = new HashMap<>();
        for (char c : s1.toCharArray()) {
            s1Count.merge(c, 1, Integer::sum);
        }

        Map<Character, Integer> s2Count = new HashMap<>();
        int l = 0;
        for (int r = 0; r < s2.length(); r++) {
            char currentChar = s2.charAt(r);
            s2Count.merge(currentChar, 1, Integer::sum);
            boolean permutationFound = s1Count.entrySet().stream()
                    .allMatch(e -> e.getValue().equals(s2Count.get(e.getKey())));
            if (permutationFound) {
                return true;
            }
            while (s2Count.get(currentChar) > s1Count.getOrDefault(currentChar, 0)) {
                s2Count.put(s2.charAt(l), s2Count.get(s2.charAt(l)) - 1);
                l++;
            }
        }
        return false;
    }
}
