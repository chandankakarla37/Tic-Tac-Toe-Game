package tictactoe;
import java.util.Random;

public class TicTacToe {
    public static void main(String[] args) {
        String currentPlayer;
        char playerSymbol;
        char computerSymbol;

        Random random = new Random();
        int toss = random.nextInt(2);

        if (toss == 0) {
            currentPlayer = "Player";
            playerSymbol = 'X';
            computerSymbol = 'O';
        } else {
            currentPlayer = "Computer";
            playerSymbol = 'O';
            computerSymbol = 'X';
        }

        System.out.println("Toss Result:");
        System.out.println(currentPlayer + " starts first");
        System.out.println("Player Symbol: " + playerSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }
}