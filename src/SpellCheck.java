import java.util.ArrayList;

/**
 * Spell Check
 * A puzzle written by Zach Blick
 * for Adventures in Algorithms
 * At Menlo School in Atherton, CA
 *
 * Completed by: Amay Srinivasan
 * */

public class SpellCheck {


    /**
     * checkWords finds all words in text that are not present in dictionary
     *
     * @param text The list of all words in the text.
     * @param dictionary The list of all accepted words.
     * @return String[] of all mispelled words in the order they appear in text. No duplicates.
     */
    public String[] checkWords(String[] text, String[] dictionary) {
        // Store misplled words and track which mispelled words have been seen
        ArrayList<String> misspelledWords = new ArrayList<>();
        // Maintain order for binary search
        ArrayList<String> seenMisspelled = new ArrayList<>();
        // Loop through all words in text
        for (String word:text) {
            // Check if word is not in the dictionary
            if (!binarySearch(dictionary,word)) {
                // Check if we have already counted the word as misspelled
                int index = binarySearchIndex(seenMisspelled , word);
                // Otherwise, add it to the list
                if (index < 0) {
                    misspelledWords.add(word);
                    // Insert at correct position
                    seenMisspelled.add(-index-1, word);
                }
            }
        }
        // to convert list of of words into an array
        return misspelledWords.toArray(new String[0]);
    }
    // To perform binary search on the dictionary
    private boolean binarySearch (String[] arr, String target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comp = arr[mid].compareTo(target);
            if (comp == 0) {
                return true;
            } else if (comp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

        }
        return false;
    }
    // To perform binary search on the thing of misspeleld, words for optimization
    private int binarySearchIndex(ArrayList<String> list, String target) {
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).compareTo(target);
            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -low - 1;
    }
}
