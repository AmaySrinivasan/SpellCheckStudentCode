public class TST {
    // Root node of TST
    private TSTNode root;

    // Inserts a word into TST
    public void insert(String word) {
        // No actions for invalid words
        if (word == null || word.isEmpty()) {
            return;
        }
        int i = 0;
        char ch = word.charAt(i);
        // Initialize the root with the first characters
        if (root == null) {
            root = new TSTNode(ch);
        }
        TSTNode current = root;
        // Move through the word's characters
        while (i < word.length()) {
            ch = word.charAt(i);
            // Moves left if the chracater is smaller
            if (ch < current.c) {
                if (current.left == null) {
                    current.left = new TSTNode(ch);
                }
                current = current.left;
            }
            // Moves right if the character is larger
            else if (ch > current.c) {
                if (current.right == null) {
                    current.right = new TSTNode(ch);
                }
                current = current.right;
            }
            // Middle if it is equal
            else {
                if (i == word.length() - 1) {
                    // Marks the end of the word
                    current.isEndOfWord = true;
                    return;
                }
                if (current.middle == null) {
                    current.middle = new TSTNode(word.charAt(i + 1));
                }
                // Moves to the middle for the next character
                current = current.middle;
                i++;
            }
        }
    }

    // Looks up a word in the TST
    public boolean lookup(String word) {
        // Nothing if the word is invalid
        if (word == null || word.isEmpty()) {
            return false;
        }
        int i = 0;
        char ch = word.charAt(i);
        TSTNode current = root;
        // Move through the tree based on comparing characters
        while (current != null) {
            // If it is less than, move left
            if (ch < current.c) {
                current = current.left;
            }
            // If it is greater than, move right
            else if (ch > current.c) {
                current = current.right;
            } else {
                // Mark if end of word (returns that it is found)
                if (i == word.length() - 1) {
                    return current.isEndOfWord;
                }
                i++;
                ch = word.charAt(i);
                // Move to the middle
                current = current.middle;
            }
        }
        // Otherwise mark that it didn't find the word
        return false;
    }

}
