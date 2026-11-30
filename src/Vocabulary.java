import java.util.ArrayList;

public class Vocabulary {
    private ArrayList<Word> words = new ArrayList<>();

    public void addWord(String english, String portuguese) {
        words.add(new Word(english, portuguese));
    }

    public void listWords() {
        for (Word word : words) {
            System.out.println(word);
        }
    }

    public int size() {
        return words.size();
    }

    public String translate(String english) {
        for (Word word : words) {
            if (word.getEnglish().equals(english)) {
                return word.getPortuguese();
            }
        }
        return "Not found";
    }
}