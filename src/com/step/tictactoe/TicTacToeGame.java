package com.step.tictactoe;

import java.util.Random;
import java.util.Scanner;

public class TicTacToeGame {

    private static final int BOARD_SIZE = 3;
    private static final char EMPTY_CELL = '-';
    private static final String HUMAN_PLAYER = "Human";
    private static final String COMPUTER_PLAYER = "Computer";
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        char[][] board = createBoard();
        Scanner scanner = new Scanner(System.in);
        String currentPlayer = decideFirstPlayer();
        char humanSymbol = currentPlayer.equals(HUMAN_PLAYER) ? 'X' : 'O';
        char computerSymbol = currentPlayer.equals(COMPUTER_PLAYER) ? 'X' : 'O';
        char currentSymbol = currentPlayer.equals(HUMAN_PLAYER) ? humanSymbol : computerSymbol;

        printBoard(board);
        System.out.println("First player: " + currentPlayer);
        System.out.println(HUMAN_PLAYER + " symbol: " + humanSymbol);
        System.out.println(COMPUTER_PLAYER + " symbol: " + computerSymbol);

        while (true) {
            int slot;

            if (currentPlayer.equals(HUMAN_PLAYER)) {
                slot = getValidHumanSlot(scanner, board);
                System.out.println("Human selected slot: " + slot);
            } else {
                slot = getComputerSlot(board);
                System.out.println("Computer selected slot: " + slot);
            }

            int[] position = convertSlotToPosition(slot);
            placeMove(board, position[0], position[1], currentSymbol);
            printBoard(board);

            if (hasWinner(board, currentSymbol)) {
                System.out.println(currentPlayer + " wins.");
                break;
            }

            if (isDraw(board)) {
                System.out.println("Game is a draw.");
                break;
            }

            if (currentPlayer.equals(HUMAN_PLAYER)) {
                currentPlayer = COMPUTER_PLAYER;
                currentSymbol = computerSymbol;
            } else {
                currentPlayer = HUMAN_PLAYER;
                currentSymbol = humanSymbol;
            }
        }
    }

    private static int getUserSlot(Scanner scanner) {
        System.out.print("Enter a slot number (1-9): ");
        return scanner.nextInt();
    }

    private static int getValidHumanSlot(Scanner scanner, char[][] board) {
        while (true) {
            int slot = getUserSlot(scanner);
            int[] position = convertSlotToPosition(slot);

            if (isValidMove(board, position[0], position[1])) {
                return slot;
            }

            System.out.println("Move rejected. Enter an empty slot from 1 to 9.");
        }
    }

    private static int[] convertSlotToPosition(int slot) {
        int row = (slot - 1) / BOARD_SIZE;
        int column = (slot - 1) % BOARD_SIZE;
        return new int[]{row, column};
    }

    private static boolean isValidMove(char[][] board, int row, int column) {
        if (row < 0 || row >= BOARD_SIZE || column < 0 || column >= BOARD_SIZE) {
            return false;
        }

        return board[row][column] == EMPTY_CELL;
    }

    private static void placeMove(char[][] board, int row, int column, char symbol) {
        board[row][column] = symbol;
    }

    private static int getComputerSlot(char[][] board) {
        while (true) {
            int slot = RANDOM.nextInt(9) + 1;
            int[] position = convertSlotToPosition(slot);

            if (isValidMove(board, position[0], position[1])) {
                return slot;
            }
        }
    }

    private static boolean hasEmptyCell(char[][] board) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                if (board[row][column] == EMPTY_CELL) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean hasWinner(char[][] board, char symbol) {
        for (int index = 0; index < BOARD_SIZE; index++) {
            if (board[index][0] == symbol && board[index][1] == symbol && board[index][2] == symbol) {
                return true;
            }

            if (board[0][index] == symbol && board[1][index] == symbol && board[2][index] == symbol) {
                return true;
            }
        }

        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }

        return board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol;
    }

    private static boolean isDraw(char[][] board) {
        return !hasEmptyCell(board) && !hasWinner(board, 'X') && !hasWinner(board, 'O');
    }

    private static String decideFirstPlayer() {
        int tossResult = RANDOM.nextInt(2);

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
