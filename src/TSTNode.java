public class TSTNode {
    // Character at the node
    char c;
    // Marker for end of Node
    boolean isEndOfWord;
    // Children nodes
    TSTNode left;
    TSTNode middle;
    TSTNode right;

    // Constructor to initialize the node with a character and with null children
    public TSTNode(char c) {
        this.c = c;
        this.isEndOfWord = false;
        left = null;
        middle = null;
        right = null;
    }
}
