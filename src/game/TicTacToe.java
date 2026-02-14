package game;

import java.awt.*;
import java.util.Scanner;

public class TicTacToe {
    private final Player[] players;
    private int matchCount = 1;
    private final Matrix matrix;
    private int playerIndex = 0;

    public TicTacToe() {
        this.matrix = new Matrix();
        this.players = new Player[] { new Player("player O", Symbol.O), new Player("player X", Symbol.X) };
    }

    public Player getCurrentPlayer() {
        return this.players[this.playerIndex];
    }

    public void launchGame() {
        while (true) {
            System.out.println("Round " + this.matchCount);
            System.out.println(this.matrix);

            Player currPlayer = getCurrentPlayer();
            playerRound(currPlayer);

            if (playerHaveWin(currPlayer)) {
                System.out.println(currPlayer.name() + " win with symbol " + currPlayer.symbol());
                break;
            } else if (gameIsEnded()) {
                System.out.println("Game end with a draw");
                break;
            }

            this.matchCount++;
            swapPlayer();
        }
    }

    private void playerRound(Player player) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(player.name() + ", Choose a cell between 1 to 9: ");
        String userInput = scanner.nextLine();

        if(userInput.equals("exit") || userInput.equals("quit")) {
            System.exit(0);
        }

        try {
            int choseCell = Integer.parseInt(userInput);

            int row = (choseCell - 1 ) / 3;
            int column = (choseCell - 1) % 3;

            try {
                this.matrix.placeSymbol(row, column, player.symbol());
            } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException $e) {
                System.out.println("This place is invalid try another one");
                playerRound(player);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input, choose a number between 1 and 9");
            playerRound(player);
        }
    }

    public Boolean playerHaveWin(Player player) {
        if (this.matchCount < 5)
            return false;

        return this.matrix.checkRow(player.symbol()) || this.matrix.checkCol(player.symbol())
                || this.matrix.checkDiag(player.symbol());
    }

    private void swapPlayer() {
        this.playerIndex = this.playerIndex == 0 ? 1 : 0;
    }

    public Boolean gameIsEnded() {
        return this.matchCount >= 9;
    }
}
