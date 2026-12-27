class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> groups = new HashMap<>();
        for (String s : strs) {
            Map<Character, Integer> charCount = new HashMap<>();
            for (int i = 0; i < s.length(); i++) {
                charCount.put(s.charAt(i), charCount.getOrDefault(s.charAt(i), 0) + 1);
            }
            groups.computeIfAbsent(charCount, x -> new ArrayList<>()).add(s);
        }
        List<List<String>> grouped = groups.entrySet()
                .stream()
                .map(e -> e.getValue())
                .collect(Collectors.toList());
        return grouped;
    }
}
