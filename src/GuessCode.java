import java.util.*;

public class GuessCode {

    private static final Scanner scanner = new Scanner(System.in);

    private static Difficulty level = Difficulty.EASY;
    private static int attemptLimit = 50;
    private static int attempts = 0;
    private static int wins = 0;
    private static int losses = 0;

    public static void main(String[] args) {

        GameUtils.createFile("records.txt");

        boolean exit = false;
        while (!exit) {
            GameUtils.clearConsole();
            System.out.println("-----Guess Code-----");
            System.out.println("1.Start game(" + "Level: " + level + " digit code," + " Limit Attempts: " + attemptLimit + ")");
            System.out.println("2.Change difficulty");
            System.out.println("3.Change attempt limit");
            System.out.println("4.Show history");
            System.out.println("5.Exit");

            int choice = GameUtils.getInt("Enter your choice: ");

            switch (choice) {
                case 1 -> startGame(GameUtils.createCode(level.getLength()));
                case 2 -> setDifficulty();
                case 3 -> setLimit();
                case 4 -> GameUtils.readHistory("records.txt");
                case 5 -> exit = true;
                default -> System.out.println("Wrong choice! Try again.");
            }
        }
        scanner.close();
    }

    private static void setLimit(){
        boolean exit = false;
        while (!exit){
            System.out.println("-----Chance Limit Attempts-----");
            int choice = GameUtils.getInt("Enter limit attempts: ");
            if (choice > 0 && choice < 1000){
                attemptLimit = choice;
                exit = true;
            }
        }
    }

    private static void setDifficulty() {
        System.out.println("Choose difficulty:\n1. Easy\n2. Medium\n3. Hard");
        int choice = GameUtils.getInt("Enter: ");
        level = switch (choice) {
            case 1 -> Difficulty.EASY;
            case 2 -> Difficulty.MEDIUM;
            case 3 -> Difficulty.HARD;
            default -> level;
        };
    }

    private static void startGame(String code) {
        attempts = 0;
        System.out.println("Game started! Try to guess a " + code.length() + "-digit code.");

        while (attempts < attemptLimit) {
            String guess = scanner.next();

            if (guess.length() != code.length()) {
                System.out.println("Code must have " + code.length() + " digits.");
                continue;
            }

            int bulls = 0, cows = 0;
            for (int i = 0; i < code.length(); i++) {
                if (guess.charAt(i) == code.charAt(i)) bulls++;
                else if (code.contains(String.valueOf(guess.charAt(i)))) cows++;
            }

            attempts++;

            if (bulls == code.length()) {
                System.out.println("🎉 You win! Code was: " + code);
                wins++;
                GameUtils.writeHistory("records.txt", level, attemptLimit, attempts, wins, losses);
                return;
            } else {
                System.out.println("Bulls: " + bulls + " | Cows: " + cows);
            }
        }

        System.out.println("❌ You lost! The code was: " + code);
        losses++;
        GameUtils.writeHistory("records.txt", level, attemptLimit, attempts, wins, losses);
    }
}


