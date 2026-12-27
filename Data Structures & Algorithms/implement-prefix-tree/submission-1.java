class PrefixTree {

    TrieNode root;

    public PrefixTree() {
        this.root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode current = this.root;
        for (char c : word.toCharArray()) {
            if (current.next.containsKey(c)) {
                current = current.next.get(c);
            } else {
                TrieNode newNode = new TrieNode();
                current.next.put(c, newNode);
                current = newNode;
            }
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        TrieNode current = this.root;
        for (char c : word.toCharArray()) {
            if (current.next.containsKey(c)) {
                current = current.next.get(c);
                if (current.isEndOfWord)
                    return true;
            } else {
                break;
            }
        }
        return false;
    }

    public boolean startsWith(String prefix) {
        TrieNode current = this.root;
        for (char c : prefix.toCharArray()) {
            if (current.next.containsKey(c)) {
                current = current.next.get(c);
            } else {
                return false;
            }
        }
        return true;
    }

    class TrieNode {
        Map<Character, TrieNode> next = new HashMap<>();
        boolean isEndOfWord = false;
    }
}
