package tictactoe;

import java.util.Scanner;

public class TicTacToe {
    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);
        int slot = sc.nextInt();
        return slot;
    }

    public static void main(String[] args) {
        System.out.print("Enter slot (1-9): ");
        int position = getUserInput();
        System.out.println("You selected: " + position);
    }
}