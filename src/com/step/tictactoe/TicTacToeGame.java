package com.step.tictactoe;

public class TicTacToeGame {

    private static final int BOARD_SIZE = 3;
    private static final char EMPTY_CELL = '-';

    public static void main(String[] args) {
        char[][] board = createBoard();
        printBoard(board);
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
