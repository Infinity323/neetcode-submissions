class Solution {

    public String encode(List<String> strs) {
        if (strs.isEmpty()) return null;
        String reduced = strs.stream().reduce("", (s1, s2) -> s1.concat(s2).concat("~"));
        return reduced.substring(0, reduced.length() - 1);
    }

    public List<String> decode(String str) {
        return str != null ? Arrays.asList(str.split("~")) : Collections.emptyList();
    }
}
