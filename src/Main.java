import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    // Constant objects
    private static final Scanner in = new Scanner(System.in);
    private static final Random random = new Random();

    // Print colors
    public static final String BLACK_B = "\u001B[40m";
    public static final String GREEN_B = "\u001B[42m";
    public static final String YELLOW_B = "\u001B[43m";
    public static final String RESET = "\u001B[0m";

    // Game rules
    private static final Pattern validWordPattern = Pattern.compile("[A-Z]{5}");
    private static final String[] words = {"AUDIO", "CAMPO", "RADIO", "NECIO", "ZORRO", "FALLO", "METRO"};
    private static final String[] initBoard = {
            BLACK_B + "□□□□□" + RESET,
            BLACK_B + "□□□□□" + RESET,
            BLACK_B + "□□□□□" + RESET,
            BLACK_B + "□□□□□" + RESET,
            BLACK_B + "□□□□□" + RESET
    };

    // Game state
    private static String currentWord;
    private static final HashSet<Integer> playedWords = new HashSet<>();
    private static int tries;
    private static String[] board;


    public static void main(String[] args) {
        boolean exit;

        do {
            board = initBoard.clone();
            tries = 0;

            chooseRandomWord();

            boolean hasGuessed = false;
            while (!hasGuessed && tries < initBoard.length) {
                printBoard();

                boolean correctInput = true;
                do {
                    System.out.print("Tu palabra: ");
                    String wordTry = in.nextLine().toUpperCase();

                    if (wordTry.equals(currentWord)) {
                        hasGuessed = true;
                    } else if (!isValidInput(wordTry)) {
                        correctInput = false;
                        System.out.println("Intento inválido");
                    } else {
                        correctInput = true;
                        compareAttempt(wordTry);
                    }
                } while (!correctInput);

                if (!hasGuessed) tries++;
            }

            if (hasGuessed) {
                System.out.println("Has adivinado la palabra!!");
            } else {
                System.out.println("Perdiste! La palabra era " + YELLOW_B + "\"" + currentWord + "\"" + RESET);
            }

            if (playedWords.size() == words.length) {
                System.out.println("-- Fin del juego: Has adivinado todas las palabras disponibles --");
                exit = true;
            } else {
                System.out.println("¿Quieres jugar de nuevo?\n1. Si\n2. No");
                exit = in.nextInt() == 2;
                in.nextLine();
            }
        } while (!exit);

        System.out.println("Hasta la proxima!");
    }

    public static void chooseRandomWord() {
        int wordIndex;

        do {
            wordIndex = random.nextInt(0, words.length);
        } while (playedWords.contains(wordIndex));

        playedWords.add(wordIndex);
        currentWord = words[wordIndex];
    }

    public static void printBoard() {
        for (String line : board) {
            System.out.println(line);
        }
    }

    public static boolean isValidInput(String input) {
        Matcher matcher = validWordPattern.matcher(input);
        return matcher.matches();
    }

    public static void compareAttempt(String attempt) {
        StringBuilder boardAttempt = new StringBuilder();

        for (int i = 0; i < attempt.length(); i++) {
            String tryLetter = String.valueOf(attempt.charAt(i));
            if (currentWord.contains(tryLetter)) {
                if (String.valueOf(currentWord.charAt(i)).equals(tryLetter)) {
                    boardAttempt.append(GREEN_B);
                } else {
                    boardAttempt.append(YELLOW_B);
                }
            } else {
                boardAttempt.append(BLACK_B);
            }

            boardAttempt.append(tryLetter).append(RESET);
        }

        board[tries] = boardAttempt.toString();
    }
}