import java.util.Scanner;

public class CrosswordGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Mini Crossword Puzzle!");
        System.out.println("Clues: ");
        System.out.println("1. A color of the sky (3 letters)");
        System.out.println("2. Opposite of hot (4 letters)");
        System.out.println("3. Not yes (2 letters)");

    
        playCrossword(sc, 1, 0);

    
    }

    public static void playCrossword(Scanner sc, int currentClue, int score) {
        if (currentClue > 3) {
          
            System.out.println("\nCrossword complete! Score: " + score + " / 3");
            return;
        }

        String userAnswer;
        switch (currentClue) {
            case 1:
                System.out.print("\nClue 1: A color of the sky (3 letters): ");
                userAnswer = sc.next();
                if (userAnswer.equalsIgnoreCase("sky") || userAnswer.equalsIgnoreCase("blue")) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Wrong! Hint: It is blue.");
                }
                break;

            case 2:
                System.out.print("\nClue 2: Opposite of hot (4 letters): ");
                userAnswer = sc.next();
                if (userAnswer.equalsIgnoreCase("cold")) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Wrong! Hint: It is cold.");
                }
                break;

            case 3:
                System.out.print("\nClue 3: Not yes (2 letters): ");
                userAnswer = sc.next();
                if (userAnswer.equalsIgnoreCase("no")) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Wrong! Hint: It is no.");
                }
                break;
        }

        // Move to next clue
        playCrossword(sc, currentClue + 1, score);
    }
}