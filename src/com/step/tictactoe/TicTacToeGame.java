package com.step.tictactoe;

import java.util.Random;
import java.util.Scanner;

public class TicTacToeGame {

    private static final int BOARD_SIZE = 3;
    private static final char EMPTY_CELL = '-';
    private static final String HUMAN_PLAYER = "Human";
    private static final String COMPUTER_PLAYER = "Computer";

    public static void main(String[] args) {
        char[][] board = createBoard();
        Scanner scanner = new Scanner(System.in);
        String currentPlayer = decideFirstPlayer();
        char humanSymbol = currentPlayer.equals(HUMAN_PLAYER) ? 'X' : 'O';
        char computerSymbol = currentPlayer.equals(COMPUTER_PLAYER) ? 'X' : 'O';
        int slot = getUserSlot(scanner);
        int[] position = convertSlotToPosition(slot);

        printBoard(board);
        System.out.println("First player: " + currentPlayer);
        System.out.println(HUMAN_PLAYER + " symbol: " + humanSymbol);
        System.out.println(COMPUTER_PLAYER + " symbol: " + computerSymbol);
        System.out.println("Selected slot: " + slot);
        System.out.println("Row: " + position[0] + ", Column: " + position[1]);
    }

    private static int getUserSlot(Scanner scanner) {
        System.out.print("Enter a slot number (1-9): ");
        return scanner.nextInt();
    }

    private static int[] convertSlotToPosition(int slot) {
        int row = (slot - 1) / BOARD_SIZE;
        int column = (slot - 1) % BOARD_SIZE;
        return new int[]{row, column};
    }

    private static String decideFirstPlayer() {
        Random random = new Random();
        int tossResult = random.nextInt(2);

        if (tossResult == 0) {
            return HUMAN_PLAYER;
        }

        return COMPUTER_PLAYER;
    }

    private static char[][] createBoard() {
        char[][] board = new char[BOARD_SIZE][BOARD_SIZE];

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                board[row][column] = EMPTY_CELL;
            }
        }

        return board;
    }

    private static void printBoard(char[][] board) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                System.out.print(board[row][column] + " ");
            }
            System.out.println();
        }
    }
}
