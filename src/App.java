import game.TicTacToe;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        launchNewParty();
    }

    public static void launchNewParty() {
        TicTacToe game = new TicTacToe();
        game.launchGame();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Try again ? [y]");

        String userResponse = scanner.nextLine().toLowerCase();
        scanner.close();

        if (userResponse.charAt(0) == 'y') {
            launchNewParty();
        } else {
            System.out.println("Bye, see you !");
        }
    }
}
