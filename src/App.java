public class App {
    public static void main(String[] args) {
        Vocabulary vocabulary = new Vocabulary();

        vocabulary.addWord("house", "casa");
        vocabulary.addWord("dog", "cachorro");
        vocabulary.addWord("book", "livro");

        System.out.println("Total: " + vocabulary.size());
        vocabulary.listWords();

        System.out.println(vocabulary.translate("dog"));
        System.out.println(vocabulary.translate("cat"));
    }
}