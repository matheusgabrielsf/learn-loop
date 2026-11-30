public class Card {
    private final String front;
    private final String back;
    private final CardType type;
    private final Level level;

    public Card(String front, String back, CardType type, Level level) {
        this.front = front;
        this.back = back;
        this.type = type;
        this.level = level;
    }

    public String getFront() {
        return front;
    }

    public String getBack() {
        return back;
    }

    public CardType getType() {
        return type;
    }

    public Level getLevel() {
        return level;
    }

    @Override
    public String toString() {
        return "[" + level + "] " + type + ": " + front + " -> " + back;
    }
}