public class Word {
    private String english;
    private String portuguese;

    public Word(String english, String portuguese) {
        this.english = english;
        this.portuguese = portuguese;
    }

    public String getEnglish() {
        return english;
    }

    public String getPortuguese() {
        return portuguese;
    }

    @Override
    public String toString() {
        return english + " = " + portuguese;
    }
}