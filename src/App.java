import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Vocabulary vocabulary = new Vocabulary();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("1 - Add word");
            System.out.println("2 - List words");
            System.out.println("3 - Translate");
            System.out.println("4 - Total words");
            System.out.println("0 - Exit");
            System.out.print("Choose: ");
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.print("English: ");
                    String english = scanner.nextLine();
                    System.out.print("Portuguese: ");
                    String portuguese = scanner.nextLine();
                    vocabulary.addWord(english, portuguese);
                    System.out.println("Word added!");
                    break;
                case "2":
                    vocabulary.listWords();
                    break;
                case "3":
                    System.out.print("English word: ");
                    String search = scanner.nextLine();
                    System.out.println(vocabulary.translate(search));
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
}