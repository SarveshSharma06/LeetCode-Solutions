package string;

import java.util.HashSet;

/**
 * @author sarvo on 3/4/21.
 */

interface Master {
    int guess(String word);
}

public class GuesstheWord {

    int getCountMatch(String word1, String word2) {
        int count = 0;
        for (int i = 0; i < word1.length(); i++) {
            if (word1.charAt(i) == word2.charAt(i)) {
                count++;
            }
        }

        return count;
    }

    void pruneList(HashSet<String> wordList, int count) {
        HashSet<String> tobedeleted = new HashSet<>();

        String guessedWord = wordList.iterator().next();
        for (String word : wordList) {
            if (getCountMatch(word, guessedWord) != count) {
                tobedeleted.add(word);
            }
        }

        for (String word : tobedeleted) {
            wordList.remove(new String(word));
        }
    }

    public void findSecretWord(String[] wordlist, Master master) {

        HashSet<String> myWordList = new HashSet<>();
        for (String word : wordlist) {
            myWordList.add(word);
        }

        int guess = 0;
        // make 10 guesses
        while (guess < 10 && myWordList.size() > 0) {
            // guess the first word
            int countMatch = master.guess(myWordList.iterator().next());
            // we will prune the wordlist that don't have same matches at that characters
            pruneList(myWordList, countMatch);
            guess++;
        }
    }
}
