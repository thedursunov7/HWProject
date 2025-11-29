package org.example;
import java.util.Random;
import java.util.Scanner;
public class Game {
    private static final Scanner scanner = new Scanner(System.in);
    private static int bestScore = -1;
        public static void startLoop() {
        boolean running = true;
        while (running) {
            clearScreen();
            int menuChoice = showMenu();
            switch (menuChoice) {
                case 1:
                    playRound();
                    break;
                case 2:
                    showScores();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    break;
            }
            if (running && menuChoice != 0) {
                System.out.print("Пожалуиста нажмите ENTER, чтобы проити в MENU...");
                if (scanner.hasNextLine()) scanner.nextLine();
                scanner.nextLine();
            }
        }
    }
    public static int showMenu() {
        System.out.println("=====================================");
        System.out.println("           Main Menu          ");
        System.out.println("=====================================");
        System.out.println("1. > Start the game");
        System.out.println("2. > Show the best ");
        System.out.println("0. > leave game");
        System.out.println("=====================================");
        System.out.print("Выберете ваш вариант: ");
        int choice = -1;
        while (true) {
            choice = readInt();
            if (choice == -1) {
                System.out.print("Пожалуйта,Нажмите 1, 2 или 0: ");
                continue;
            }
            if (choice >= 0 && choice <= 2) {
                break;
            } else {
                System.out.print("Извините но это не верный выбор. Нажмите 1, 2 или 0: ");
            }
        }
        return choice;
    }
    public static void showScores() {
        clearScreen();
        System.out.println("=====================================");
        System.out.println("          THE BEST SCORES WILL BE LOADED         ");
        System.out.println("=====================================");
        if (bestScore != -1) {
            System.out.println("Current record: " + bestScore + " attempts.");
        } else {
            System.out.println("No scores found.");
        }
        System.out.println("=====================================");
    }
    public static void playRound() {
        clearScreen();
        int maxNumber = selectDifficulty();
        Random random = new Random();
        int secretNumber = random.nextInt(maxNumber) + 1;
        int attempts = 0;
        boolean guessed = false;

        System.out.println("--- Starting round ---! ---");
        System.out.println("I guessed a number from 1 to  " + maxNumber + ".");

        final int MAX_ATTEMPTS = 10;
        while (!guessed) {
            if (attempts >= MAX_ATTEMPTS) {
                clearScreen();
                System.out.println(" You have run out of attempts! The intended number was: " + secretNumber);
                break;
            }
            attempts++;
            System.out.print("Attempt " + attempts + " (from " + MAX_ATTEMPTS + "): Press your number: ");
            int guess = readInt();
            if (guess == -1) {
                attempts--;
                continue;
            }
            if (guess < secretNumber) {
                System.out.println("⬇ ПОНИЖЕНИЕ!");
            } else if (guess > secretNumber) {
                System.out.println("⬆ ПОВЫШЕНИЕ!");
            } else {
                guessed = true;
                System.out.println(" You guessed it! The number was: " + secretNumber);
                System.out.println(" You need it " + attempts + " attempts.");

                if (bestScore == -1 || attempts < bestScore) {
                    bestScore = attempts;
                    System.out.println(" ЛУЧШИЙ РЕКОРД БЫЛ: !");
                }
            }
        }
    }
    public static int selectDifficulty() {
        int max = 100;
        System.out.println("ВЫБЕРИТЕ ВАШ ЛВЛ: :");
        System.out.println("1. ЛЕГКИЙ (1 - 50)");
        System.out.println("2. СРЕДНИЙ (1 - 100) - По умолчанию");
        System.out.println("3. ТЯЖЕЛЫЙ (1 - 500)");
        System.out.print("ВВЕДИТЕ ЦИФРУ (1, 2 или 3): ");
        int choice = -1;
        while (choice == -1) {
            choice = readInt();
            if (choice == -1) {
                System.out.print("ПОЖАЛУИСТА, НАЖМИТЕ  1, 2 или 3: ");
                continue;
            }
            switch (choice) {
                case 1:
                    max = 50;
                    break;
                case 2:
                    max = 100;
                    break;
                case 3:
                    max = 500;
                    break;
                default:
                    System.out.print("ОТВЕТ НЕ ВЕРНЫЙ.ИСТОЛЬЗУЙТЕ СРЕДНИЙ (1 - 100). НАЖМИТЕ ЧТОБФ ПРОДОЛЖИТЬ ");
                    if (scanner.hasNextLine()) scanner.nextLine();
                    scanner.nextLine();
                    choice = 2;
                    break;
            }
        }
        clearScreen();
        return max;
    }
    public static int readInt() {
        while (!scanner.hasNextInt()) {
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Try again.");
            } else {
                System.out.println(" Incorrect input: '" + input + "'. Please, enter the whole number: .");
            }
            return -1;
        }
        int number = scanner.nextInt();
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
        return number;
    }
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println(" ");
        }
    }
}