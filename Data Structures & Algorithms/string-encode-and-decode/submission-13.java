class Solution {

    public String encode(List<String> strs) {
        if (strs.isEmpty()) {
            return null;
        }
        StringBuilder encoded = new StringBuilder("");
        for (String s : strs) {
            encoded.append("#");
            // we can do this since individual words have max 200 char length
            encoded.append(String.format("%03d", s.length()));
            encoded.append(s);
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();
        if (str == null) {
            return decoded;
        }
        int l = 0;
        while (l < str.length()) {
            int length = Integer.parseInt(str.substring(l + 1, l + 4));
            String decodedWord = str.substring(l + 4, l + 4 + length);
            decoded.add(decodedWord);
            l += 4 + length;
        }
        return decoded;
    }
}
