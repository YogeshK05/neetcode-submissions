class WordDictionary {
    TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            if (!node.children.containsKey(c))
                node.children.put(c, new TrieNode());
            node = node.children.get(c);
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        return findWord(word, root, 0);
    }

    private boolean findWord(String word, TrieNode node, int i) {
        if (i == word.length())
            return node.isEnd;
        char c = word.charAt(i);
        if (c != '.' && node.children.containsKey(c))
            return findWord(word, node.children.get(c), i + 1);
        if (c == '.')
            for (Map.Entry<Character, TrieNode> e : node.children.entrySet())
                if (findWord(word, e.getValue(), i + 1))
                    return true;
        return false;
    }

    class TrieNode {
        HashMap<Character, TrieNode> children;
        boolean isEnd;

        public TrieNode() {
            children = new HashMap<>();
            isEnd = false;
        }
    }
}
