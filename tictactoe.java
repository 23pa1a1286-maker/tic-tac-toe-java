import java.util.Scanner;

public class TicTacToe {
    // Create 3x3 board
    static char[][] board = new char[3][3];
    // Initialize board with empty spaces
    static void initializeBoard() {
        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) {
                board[i][j]=' ';
            }
        }
    }
    // Display the board
    static void displayBoard() {
        System.out.println("-------------");
        for (int i=0;i<3;i++) {
            System.out.print("| ");
            for (intj=0;j<3;j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
    // Check for winner
    static boolean checkWinner(char player) {
        // Check rows
        for (int i=0;i<3;i++) {
            if (board[i][0]==player &&
                board[i][1]==player &&
                board[i][2]==player) {
                return true;
            }
        }
        // Check columns
        for (int j=0;j<3;j++) {
            if (board[0][j]==player &&
                board[1][j]==player &&
                board[2][j]==player) {
                return true;
            }
        }
        // Check diagonals
        if (board[0][0]==player &&
            board[1][1]==player &&
            board[2][2]==player) {
            return true;
        }
        if (board[0][2]==player &&
            board[1][1]==player &&
            board[2][0]==player) {
            return true;
        }

        return false;
    }
    // Check if board is full (draw)
    static boolean isBoardFull() {
        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) {
                if (board[i][j]==' ') {
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char currentPlayer = 'X';
        boolean playAgain;
        System.out.println("Welcome to Tic Tac Toe!");
        System.out.println("Enter row and column (0 to 2)");
        System.out.println("Example: 0 1");
        do {
            initializeBoard();
            boolean gameOver=false;
            while (!gameOver) {
                displayBoard();
                System.out.println("Player "+currentPlayer +",enter row and column:");
                int row=sc.nextInt();
                int col=sc.nextInt();
                // Input validation
                if (row<0||row>2||col<0||col>2) {
                    System.out.println("Invalid position! Try again.");
                    continue;
                }
                if (board[row][col] != ' ') {
                    System.out.println("Cell already occupied! Try again.");
                    continue;
                }
                // Place symbol
                board[row][col] = currentPlayer;
                // Check winner
                if (checkWinner(currentPlayer)) {
                    displayBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameOver = true;
                }
                // Check draw
                else if (isBoardFull()) {
                    displayBoard();
                    System.out.println("Game is a draw!");
                    gameOver = true;
                }
                // Switch player
                else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }
            System.out.println("Do you want to play again? (yes/no)");
            playAgain = sc.next().equalsIgnoreCase("yes");
            currentPlayer = 'X';

        } while (playAgain);

        System.out.println("Thank you for playing!");
        sc.close();
    }
}
