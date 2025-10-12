public class Trie {
    // Root of the trie
    private TrieNode root;

    // Constructor to initialize trie with empty root node
    Trie() {
        root = new TrieNode();
    }

    // Inserts a word into the trie
    public void insert(String word) {
        TrieNode current = root;
        // Go through each character of the word
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int index = (int) ch;
            // Creates a new node if the character's child does not exist
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }
            // Goes to the next child node
            current = current.children[index];

        }
        // Marks the end of the word
        current.isEndWord = true;
    }

    // Checks if a word exists in the trie
    public boolean lookup(String word) {
        TrieNode current = root;
        // Moves through each character in the word
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int index = (int) ch;
            // If the character doesn't exist, return false
            if (current.children[index] == null) {
                return false;
            }
            // Move to the next child node
            current = current.children[index];
        }
        // Return true if it is a complete word (exists in trie)
        return current.isEndWord;
    }
}
