import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        CardManager manager = new CardManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("1 - Add card");
            System.out.println("2 - List all cards");
            System.out.println("3 - List by level");
            System.out.println("4 - List by type");
            System.out.println("5 - Total cards");
            System.out.println("0 - Exit");
            System.out.print("Choose: ");
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    addCard(manager, scanner);
                    break;
                case "2":
                    printCards(manager.getAll());
                    break;
                case "3":
                    listByLevel(manager, scanner);
                    break;
                case "4":
                    listByType(manager, scanner);
                    break;
                case "5":
                    System.out.println("Total: " + manager.size());
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }

        scanner.close();
    }

    private static void addCard(CardManager manager, Scanner scanner) {
        CardType type = readType(scanner);
        if (type == null) {
            System.out.println("Invalid type");
            return;
        }

        Level level = readLevel(scanner);
        if (level == null) {
            System.out.println("Invalid level");
            return;
        }

        System.out.print("Front: ");
        String front = scanner.nextLine();
        System.out.print("Back: ");
        String back = scanner.nextLine();

        manager.addCard(new Card(front, back, type, level));
        System.out.println("Card added!");
    }

    private static void listByLevel(CardManager manager, Scanner scanner) {
        Level level = readLevel(scanner);
        if (level == null) {
            System.out.println("Invalid level");
            return;
        }
        printCards(manager.filterByLevel(level));
    }

    private static void listByType(CardManager manager, Scanner scanner) {
        CardType type = readType(scanner);
        if (type == null) {
            System.out.println("Invalid type");
            return;
        }
        printCards(manager.filterByType(type));
    }

    private static Level readLevel(Scanner scanner) {
        System.out.println("1 - Beginner");
        System.out.println("2 - Intermediate");
        System.out.println("3 - Advanced");
        System.out.print("Level: ");
        String option = scanner.nextLine();

        switch (option) {
            case "1":
                return Level.BEGINNER;
            case "2":
                return Level.INTERMEDIATE;
            case "3":
                return Level.ADVANCED;
            default:
                return null;
        }
    }

    private static CardType readType(Scanner scanner) {
        System.out.println("1 - Word");
        System.out.println("2 - Phrase");
        System.out.println("3 - Tip");
        System.out.print("Type: ");
        String option = scanner.nextLine();

        switch (option) {
            case "1":
                return CardType.WORD;
            case "2":
                return CardType.PHRASE;
            case "3":
                return CardType.TIP;
            default:
                return null;
        }
    }

    private static void printCards(ArrayList<Card> cards) {
        if (cards.isEmpty()) {
            System.out.println("No cards found");
            return;
        }
        for (Card card : cards) {
            System.out.println(card);
        }
    }
}