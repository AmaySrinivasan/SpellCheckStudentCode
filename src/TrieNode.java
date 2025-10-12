public class TrieNode {
    // Array for child nodes (with 256 possible characters for ascii)
    TrieNode[] children;
    // Marker for end of word
    boolean isEndWord;

    // Constructor to initialize children and set isendword to false
    TrieNode() {
        children = new TrieNode[256];
        isEndWord = false;
    }
}
