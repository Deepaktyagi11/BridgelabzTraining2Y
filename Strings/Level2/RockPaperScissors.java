package com.gla.Strings.Level2;
import java.util.Scanner;

public class RockPaperScissors {

    public static String computerChoice() {

        int choice = (int)(Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }

    public static String findWinner(String user, String computer) {

        if (user.equals(computer)) {
            return "Draw";
        }

        if ((user.equals("Rock") && computer.equals("Scissors")) ||
                (user.equals("Paper") && computer.equals("Rock")) ||
                (user.equals("Scissors") && computer.equals("Paper"))) {

            return "User";
        }

        return "Computer";
    }

    public static String[][] calculateStats(int userWins,
                                            int computerWins,
                                            int draws,
                                            int totalGames) {

        double userPercentage =
                (userWins * 100.0) / totalGames;

        double computerPercentage =
                (computerWins * 100.0) / totalGames;

        String[][] stats = new String[3][2];

        stats[0][0] = "User";
        stats[0][1] = String.valueOf(userPercentage);

        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerPercentage);

        stats[2][0] = "Draw";
        stats[2][1] = String.valueOf(draws);

        return stats;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int games = sc.nextInt();

        int userWins = 0;
        int computerWins = 0;
        int draws = 0;

        System.out.println("\n1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        for (int i = 1; i <= games; i++) {

            System.out.print("\nGame " + i + " - Enter choice: ");
            int choice = sc.nextInt();

            String user;

            if (choice == 1) {
                user = "Rock";
            } else if (choice == 2) {
                user = "Paper";
            } else {
                user = "Scissors";
            }

            String computer = computerChoice();

            String winner = findWinner(user, computer);

            if (winner.equals("User")) {
                userWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            } else {
                draws++;
            }

            System.out.println("User: " + user);
            System.out.println("Computer: " + computer);
            System.out.println("Winner: " + winner);
        }

        String[][] stats =
                calculateStats(
                        userWins,
                        computerWins,
                        draws,
                        games
                );

        System.out.println("\n===== GAME STATISTICS =====");
        System.out.println("Player\tPercentage/Count");
        System.out.println("--------------------------");

        System.out.println(
                stats[0][0] + "\t" +
                        stats[0][1] + "%"
        );

        System.out.println(
                stats[1][0] + "\t" +
                        stats[1][1] + "%"
        );

        System.out.println(
                stats[2][0] + "\t" +
                        stats[2][1]
        );

        sc.close();
    }
}
