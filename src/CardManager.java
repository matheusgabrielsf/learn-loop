import java.util.ArrayList;

public class CardManager {
    private final ArrayList<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public ArrayList<Card> getAll() {
        return new ArrayList<>(cards);
    }

    public ArrayList<Card> filterByLevel(Level level) {
        ArrayList<Card> result = new ArrayList<>();
        for (Card card : cards) {
            if (card.getLevel() == level) {
                result.add(card);
            }
        }
        return result;
    }

    public ArrayList<Card> filterByType(CardType type) {
        ArrayList<Card> result = new ArrayList<>();
        for (Card card : cards) {
            if (card.getType() == type) {
                result.add(card);
            }
        }
        return result;
    }

    public int size() {
        return cards.size();
    }
}