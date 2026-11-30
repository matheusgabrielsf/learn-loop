public class Playground {
    public static void main(String[] args) {
        Card card1 = new Card("house", "casa", CardType.WORD, Level.BEGINNER);
        Card card2 = new Card("How are you doing?", "Como você está?", CardType.PHRASE, Level.BEGINNER);

        System.out.println(card1);
        System.out.println(card2);
        System.out.println(card1.getLevel());
    }
}