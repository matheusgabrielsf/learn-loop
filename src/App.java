import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<Word> words = new ArrayList<>();

        words.add(new Word("house", "casa"));
        words.add(new Word("dog", "cachorro"));
        words.add(new Word("book", "livro"));
        words.add(new Word("water", "água"));
        words.add(new Word("juice", "suco"));

        System.out.println("Total: " + words.size());
        System.out.println(words.get(0).getPortuguese());

        for (Word word : words) {
            System.out.println(word.getPortuguese());
        }
        System.out.println(words.get(words.size() - 1).getPortuguese());
    }
}