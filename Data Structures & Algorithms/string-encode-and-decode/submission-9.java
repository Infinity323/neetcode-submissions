class Solution {

    private static final String DELIMITER = "#$@@+";

    public String encode(List<String> strs) {
        if (strs.isEmpty()) {
            return null;
        }
        return String.join(DELIMITER, strs);
    }

    public List<String> decode(String str) {
        if (str == null) {
            return new ArrayList<>();
        }
        return Arrays.asList(str.split(Pattern.quote(DELIMITER), -1));
    }
}
