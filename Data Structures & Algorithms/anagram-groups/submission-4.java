class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> groupedStrings = new HashMap<>();
        for (String s : strs) {
            // get char count in the string
            Map<Character, Integer> sCount = new HashMap<>();
            for (char c : s.toCharArray()) {
                sCount.put(c, sCount.getOrDefault(c, 0) + 1);
            }
            groupedStrings.computeIfAbsent(sCount, val -> new ArrayList<>()).add(s);
        }
        return groupedStrings.values().stream().collect(Collectors.toList());
    }
}
