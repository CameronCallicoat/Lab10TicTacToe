import java.util.Scanner;

public class TicTacToe {
    static String[][] board = new String[3][3];

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String player1 = "X";
        String player2 = "O";
        int p1row;
        int p1col;
        int p2row;
        int p2col;
        boolean player1Valid;
        boolean player2Valid;
        boolean gameOver;
        boolean playAgain;


        do {
            clearBoard();
            gameOver = false;
            System.out.println("Welcome to Tic Tac Toe!");
            displayBoard();

            do {
                do {
                    System.out.println("Player 1 (X)'s turn.");
                    p1row = InputHelper.getRangedInt(scan, "Enter your row move", 1, 3) - 1;
                    p1col = InputHelper.getRangedInt(scan, "Enter your column move", 1, 3) - 1;
                    player1Valid = isValidMove(p1row, p1col);
                    if (!player1Valid) {
                        System.out.println("That space is already taken, Try again.");
                    }
                } while (!player1Valid);

                board[p1row][p1col] = player1;
                displayBoard();

                if (isWin(player1)) {
                    System.out.println("Player 1 Wins!");
                    gameOver = true;
                } else if (isTie()) {
                    System.out.println("Tie game!");
                    gameOver = true;
                }

                if (!gameOver) {
                    do {
                        System.out.println("Player 2 (O)'s turn.");
                        p2row = InputHelper.getRangedInt(scan, "Enter your row move", 1, 3) - 1;
                        p2col = InputHelper.getRangedInt(scan, "Enter your column move", 1, 3) - 1;
                        player2Valid = isValidMove(p2row, p2col);
                        if (!player2Valid) {
                            System.out.println("That space is already taken, Try again!");
                        }
                    } while (!player2Valid);

                    board[p2row][p2col] = player2;
                    displayBoard();

                    if (isWin(player2)) {
                        System.out.println("Player 2 Wins!");
                        gameOver = true;
                    } else if (isTie()) {
                        System.out.println("Tie game!");
                        gameOver = true;
                    }
                }
            } while (!gameOver);

            playAgain = InputHelper.getYNConfirm(scan, "Would you like to play again?");
        } while (playAgain);

        System.out.println("Thanks for playing!");
    }
private static void clearBoard() {
    board[0][0] = "-";
    board[0][1] = "-";
    board[0][2] = "-";
    board[1][0] = "-";
    board[1][1] = "-";
    board[1][2] = "-";
    board[2][0] = "-";
    board[2][1] = "-";
    board[2][2] = "-";
}

private static void displayBoard() {
    System.out.println();
    System.out.println(board[0][0] + " " + board[0][1] + " " + board[0][2]);
    System.out.println(board[1][0] + " " + board[1][1] + " " + board[1][2]);
    System.out.println(board[2][0] + " " + board[2][1] + " " + board[2][2]);
    System.out.println();
}

private static boolean isValidMove(int row, int col) {
    return board[row][col].equals("-");
}

private static boolean isWin(String player) {
    return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
}

private static boolean isRowWin(String player) {
    if (board[0][0].equals(player) && board[0][1].equals(player) && board[0][2].equals(player)) {
        return true;
    }
    if (board[1][0].equals(player) && board[1][1].equals(player) && board[1][2].equals(player)) {
        return true;
    }
    return board[2][0].equals(player) && board[2][1].equals(player) && board[2][2].equals(player);
}

private static boolean isColWin(String player) {
    if (board[0][0].equals(player) && board[1][0].equals(player) && board[2][0].equals(player)) {
        return true;
    }
    if (board[0][1].equals(player) && board[1][1].equals(player) && board[2][1].equals(player)) {
        return true;
    }
    return board[0][2].equals(player) && board[1][2].equals(player) && board[2][2].equals(player);
}

private static boolean isDiagonalWin(String player) {
    if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) {
        return true;
    }
    return board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player);
}

private static boolean isTie() {
    return !board[0][0].equals("-") && !board[0][1].equals("-") && !board[0][2].equals("-")
            && !board[1][0].equals("-") && !board[1][1].equals("-") && !board[1][2].equals("-")
            && !board[2][0].equals("-") && !board[2][1].equals("-") && !board[2][2].equals("-");
    }
}


