import java.util.ArrayList;

/**
 * Spell Check
 * A puzzle written by Zach Blick
 * for Adventures in Algorithms
 * At Menlo School in Atherton, CA
 * <p>
 * Completed by: Amay Srinivasan
 */

public class SpellCheck {


    /**
     * checkWords finds all words in text that are not present in dictionary
     *
     * @param text       The list of all words in the text.
     * @param dictionary The list of all accepted words.
     * @return String[] of all mispelled words in the order they appear in text. No duplicates.
     */
    public String[] checkWords(String[] text, String[] dictionary) {
        // TST to store dictionary words
        TST dictionaryTST = new TST();
        // TST to store already misspell words
        TST misspelledTST = new TST();
        // Inserts dictionary words into TST
        for (String word : dictionary) {
            dictionaryTST.insert(word);
        }
        // Array of misspelled words
        ArrayList<String> misspelled = new ArrayList<>();
        // Checks each word in the text
        for (String word : text) {
            if (!dictionaryTST.lookup(word)) {
                // If it isn't in the dictionary and hasn't been identified as misspelled, add it (prevent duplicates)
                if (!misspelledTST.lookup(word)) {
                    misspelled.add(word);
                    misspelledTST.insert(word);
                }
            }
        }
        // Converts teh list to an array to return
        return misspelled.toArray(new String[0]);
    }

}
